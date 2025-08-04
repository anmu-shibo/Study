package org.example.demodashscope.controller;

import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import io.reactivex.Flowable;
import jakarta.servlet.http.HttpServletResponse;
import org.example.demodashscope.bean.DashscopeBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.ComponentScan;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Arrays;


@RestController
@ComponentScan(basePackages = {"org/example/demodashscope", "controller"})
public class DashScopeAi {

    private static final Logger logger = LoggerFactory.getLogger(DashScopeAi.class);
    private static StringBuilder fullContent = new StringBuilder();

    /**
     * 处理生成结果
     *
     * @param message 生成结果对象
     */
    private static void handleGenerationResult(GenerationResult message) {
        String content = message.getOutput().getChoices().get(0).getMessage().getContent();
        fullContent.append(content);
        System.out.println(content);
    }


    public static String streamCallWithMessage(Generation gen, Message userMsg)
            throws NoApiKeyException, ApiException, InputRequiredException {
        GenerationParam param = buildGenerationParam(userMsg);
        System.out.println("流式输出内容为：");
        Flowable<GenerationResult> result = gen.streamCall(param);
        result.blockingForEach(message -> handleGenerationResult(message));
        return fullContent.toString();
    }

    /**
     * 根据消息生成流式输出
     *
     * @param userMsg 用户消息对象
     * @return 流式输出结果
     */
    private static GenerationParam buildGenerationParam(Message userMsg) {
        return GenerationParam.builder()
                // 若没有配置环境变量，请用阿里云百炼API Key将下行替换为：.apiKey("sk-xxx")
                .apiKey("sk-7a99782e10574b008fa30bbb2efb3b7e")
                .model("qwen-plus")   // 此处以qwen-plus为例，您可按需更换模型名称。模型列表：https://help.aliyun.com/zh/model-studio/getting-started/models
                .messages(Arrays.asList(userMsg))
                .resultFormat(GenerationParam.ResultFormat.MESSAGE)
                // Qwen3模型通过enable_thinking参数控制思考过程（开源版默认True，商业版默认False）
                // 使用Qwen3开源版模型时，若未启用流式输出，请将下行取消注释，否则会报错
                .incrementalOutput(true)
                .build();
    }

    @PostMapping("/dashscope/test")
    @ResponseBody
    public String demo(@RequestBody List<DashscopeBean> messages, HttpServletResponse res) throws IOException {
        if (messages == null || messages.isEmpty()) {
            res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            return "Request body cannot be empty";
        }

        // 打印接收到的原始JSON和消息内容
        ObjectMapper objectMapper = new ObjectMapper();
        logger.info("Received raw JSON: {}", objectMapper.writeValueAsString(messages));
        logger.info("Deserialized messages: {}", messages);
        for (DashscopeBean message : messages) {
            logger.info("Message details - user: {}, content: {}", message.getRole(), message.getContent());
            if (message.getRole() == null) {
                logger.warn("User field is null in received message");
            }
        }

        String str = null;
        try {
            Generation gen = new Generation();
            // 只处理第一个消息的内容
            String requestMessage = messages.get(0).getContent();
            Message userMsg = Message.builder().role(Role.USER.getValue()).content(requestMessage).build();
            str = streamCallWithMessage(gen, userMsg);
        } catch (ApiException | NoApiKeyException | InputRequiredException  e) {
            logger.error("An exception occurred: {}", e.getMessage());
            res.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return "Error processing request: " + e.getMessage();
        }
        return str;
    }

}


package org.example.demodashscope.controller;


import org.example.demodashscope.bean.Person;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLEncoder;

@RestController
public class TestController01 {
    @RequestMapping( "/test01")
    public String TestController01(Person person) {
        return "ok";
    }


    @RequestMapping("/test02")
    public String TestController02(Person person,
                                   @RequestParam("headerImg") MultipartFile headerImgFile,
                                   @RequestParam("lifeImg")MultipartFile[] lifeImgFiles) throws IOException {
        //获取原始文件名
        String originalFilename = headerImgFile.getOriginalFilename();
        //文件大小
        long size = headerImgFile.getSize();
        //获取文件流
        InputStream inputStream = headerImgFile.getInputStream();
        //文件保存
        headerImgFile.transferTo(new File("/Users/wangyong/Desktop/" + originalFilename));
        return "ok";
    }


    @RequestMapping("/test03")
    public String TestController03(HttpEntity<Person> entity) {
        //获取请求体
        Person person = entity.getBody();
        //获取请求头中的内容
        entity.getHeaders();
        return "ok";
    }

    @RequestMapping("/test04")
    //ResponseEntity<byte[]>返回类型，表示返回的是一个字节数组，也就是文件流，并且指定了文件类型为二进制流
    public ResponseEntity<InputStreamResource> TestController04() throws IOException {
        FileInputStream  fileInputStream = new FileInputStream("/Users/wangyong/Desktop/1.jpg");

        //1.文件名中文会乱码，需要编码
        String encode = URLEncoder.encode("中文", "UTF-8");

        //2.文件太大会内存溢出oom,应该使用InputStreamResource封装文件流
        InputStreamResource inputStreamResource = new InputStreamResource(fileInputStream);
        //ResponseEntity.ok()调用这个方法，表示返回的状态码为200，表示内容类型是字节流、文件大小
        ResponseEntity<InputStreamResource> body = ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(fileInputStream.available())//文件大小
                //HttpHeaders.CONTENT_DISPOSITION表示内容处理方式，这里是作为附件下载，并且指定下载的文件名为1.jpg
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + encode)
                .body(inputStreamResource);
        return body;
    }
}

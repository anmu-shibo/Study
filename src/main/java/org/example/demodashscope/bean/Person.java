package org.example.demodashscope.bean;


import lombok.Data;

@Data
public class Person {
    //username-zhangsan&password-111111&cellphone-222222&agreement=on
    private String username;
    private String password;
    private String cellphone;
    private Boolean agreement;
}

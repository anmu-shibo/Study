package org.example.springjdbclearn.bean;


import lombok.Data;

@Data
public class Customer {
    private Integer customerId;
    private Character customerName;
    private Character customerEmail;
}

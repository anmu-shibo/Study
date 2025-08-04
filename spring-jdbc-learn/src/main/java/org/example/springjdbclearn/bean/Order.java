package org.example.springjdbclearn.bean;


import lombok.Data;

import java.math.BigDecimal;
import java.sql.Date;

@Data
public class Order {

    public Integer orderId;
    public Date orderDate;
    public BigDecimal amount;
    public Integer customerId;
}

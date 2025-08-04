package org.example.springjdbclearn;
import java.math.BigDecimal;
import java.sql.Date;

import org.example.springjdbclearn.bean.Order;
import org.example.springjdbclearn.dao.OrderDao;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class OrderDaoTest {

    @Autowired
    OrderDao orderDao;

    @Test
    public void testOrderDao() {

        Order order = new Order();
        order.setOrderId(5);
        order.setOrderDate(new Date(new java.util.Date().getTime()));
        order.setAmount(new BigDecimal("64.87"));
        order.setCustomerId(104);
        Order resultOrder = orderDao.getOrderById(1);
        System.out.println(resultOrder);
        orderDao.updateOrder(order);
        orderDao.deleteOrder(4);
        orderDao.retriveOrder(order);
    }
}

package org.example.springjdbclearn.dao;


import org.example.springjdbclearn.bean.Order;

import java.math.BigDecimal;
import java.util.Date;

public interface OrderDao {

    /**
     * 根据订单id查询订单
     * @param id
     * @return
     */
    Order getOrderById(int id);

    /**
     * 修改订单
     * @param order
     */
    void updateOrder(Order order);

    /**
     * 删除订单
     * @param id
     */
    void deleteOrder(int id);

    /**
     * 增加订单
     * @param order
     */
    void retriveOrder(Order order);

}

package org.example.springjdbclearn.service;

import org.example.springjdbclearn.bean.Order;
import org.springframework.beans.factory.annotation.Autowired;

public interface OrderService {

    /**
     * 新增订单
     * @param order
     */
    void addOrder(Order order);

    /**
     * 根据订单id删除订单
     * @param id
     */
    void deleteOrderById(int id);

    /**
     * 修改订单
     * @param order
     */
    void updateOrder(Order order);

    /**
     * 根据订单id查询订单
     * @param id
     * @return
     */
    Order getOrder(int id);
}

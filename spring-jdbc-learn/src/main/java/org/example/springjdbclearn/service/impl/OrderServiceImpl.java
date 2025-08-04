package org.example.springjdbclearn.service.impl;


import org.example.springjdbclearn.bean.Order;
import org.example.springjdbclearn.dao.OrderDao;
import org.example.springjdbclearn.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service //要求controller不能直接调用dao，只能调service
public class OrderServiceImpl implements OrderService {

    @Autowired
    OrderDao orderDao;
    @Override
    public void addOrder(Order order) {

    }

    @Override
    public void deleteOrderById(int id) {

    }

    @Override
    public void updateOrder(Order order) {

    }

    @Override
    public Order getOrder(int id) {
        return null;
    }
}

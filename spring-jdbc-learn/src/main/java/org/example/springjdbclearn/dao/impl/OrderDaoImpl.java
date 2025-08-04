package org.example.springjdbclearn.dao.impl;

import org.example.springjdbclearn.bean.Order;
import org.example.springjdbclearn.dao.OrderDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderDaoImpl implements OrderDao {

    @Autowired
    JdbcTemplate jdbcTemplate;
    @Override
    public Order getOrderById(int id) {
        String sql = "select * from orders where order_id=?";
        Order order = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Order.class), id);
        System.out.println("获取成功");
        return order;
    }
    @Override
    public void updateOrder(Order order) {
        String sql = "update orders set order_date=?,amount=?,customer_id=? where order_id=?";
        jdbcTemplate.update(sql,
                order.getOrderDate(),
                order.getAmount(),
                order.getCustomerId(),
                order.getOrderId());
        System.out.println("更新成功");
    }

    @Override
    public void deleteOrder(int id) {
        String sql = "delete from orders where order_id=?";
        jdbcTemplate.update(sql,id);
        System.out.println("删除成功");
    }

    @Override
    public void retriveOrder(Order order) {
        String sql = "insert into orders(order_date,amount,customer_id,order_id) values (?,?,?,?)";
        jdbcTemplate.update(sql,
                order.getOrderDate(),
                order.getAmount(),
                order.getCustomerId(),
                order.getOrderId());
        System.out.println("插入成功");
    }

}

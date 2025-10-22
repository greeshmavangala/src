package com.codegnan.service;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.exceptions.OrderNotFoundException;
import com.codegnan.model.Order;

public interface OrderService {

    int createOrder(Order order) throws SQLException, OrderNotFoundException;

    boolean getOrder(Order order) throws SQLException, OrderNotFoundException;

    List<Order> getAllOrders() throws SQLException, OrderNotFoundException;

    boolean updateOrder(Order order) throws SQLException, OrderNotFoundException;

    boolean deleteOrder(int id) throws SQLException, OrderNotFoundException;

	Order getOrder(int id) throws OrderNotFoundException, SQLException;
}

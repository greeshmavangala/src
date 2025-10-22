package com.codegnan.DAO;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.exceptions.OrderNotFoundException;
import com.codegnan.model.Order;

public interface OrderDAO {

    int addOrder(Order order) throws OrderNotFoundException, SQLException;

    Order getOrderById(int id) throws OrderNotFoundException, SQLException;

    List<Order> getAllOrders() throws OrderNotFoundException, SQLException;

    boolean updateOrder(Order order) throws OrderNotFoundException, SQLException;

    boolean deleteOrder(int id) throws OrderNotFoundException, SQLException;
}

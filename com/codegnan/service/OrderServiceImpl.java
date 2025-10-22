package com.codegnan.service;


import java.sql.SQLException;
import java.util.List;

import com.codegnan.DAO.OrderDAOImpl;
import com.codegnan.exceptions.OrderNotFoundException;
import com.codegnan.model.Order;

public class OrderServiceImpl implements OrderService {

    private final OrderDAOImpl dao = new OrderDAOImpl();

    @Override
    public int createOrder(Order order) throws  OrderNotFoundException, SQLException {
        return dao.addOrder(order);
    }

    @Override
    public Order getOrder(int id) throws OrderNotFoundException, SQLException {
        Order order = dao.getOrderById(id);
        if (order == null) {
            throw new OrderNotFoundException("Order not found with ID: " + id);
        }
        return order;
    }

    @Override
    public List<Order> getAllOrders() throws OrderNotFoundException, SQLException {
        return dao.getAllOrders();
    }

    @Override
    public boolean updateOrder(Order order) throws OrderNotFoundException, SQLException {
        return dao.updateOrder(order);
    }

    @Override
    public boolean deleteOrder(int id) throws OrderNotFoundException, SQLException {
        return dao.deleteOrder(id);
    }

	@Override
	public boolean getOrder(Order order) throws SQLException, OrderNotFoundException {
		// TODO Auto-generated method stub
		return false;
	}
}

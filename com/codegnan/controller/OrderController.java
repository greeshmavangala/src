package com.codegnan.controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.codegnan.exceptions.OrderNotFoundException;
import com.codegnan.model.Order;
import com.codegnan.service.OrderService;
import com.codegnan.service.OrderServiceImpl;

public class OrderController {

    private static final OrderService orderService = new OrderServiceImpl();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) throws OrderNotFoundException, SQLException {
        while (true) {
            System.out.println("\n--- ORDER MANAGEMENT ---");
            System.out.println("1. Add Order");
            System.out.println("2. Update Order");
            System.out.println("3. Delete Order");
            System.out.println("4. Get Order By ID");
            System.out.println("5. Get All Orders");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addOrder();
            } else if (choice == 2) {
                updateOrder();
            } else if (choice == 3) {
                deleteOrder();
            } else if (choice == 4) {
                getOrderById();
            } else if (choice == 5) {
                getAllOrders();
            } else if (choice == 0) {
                System.out.println("Exiting");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    private static void addOrder() throws SQLException, OrderNotFoundException {
        System.out.print("Enter Order ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Customer Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Product Name: ");
        String product = scanner.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        Order order = new Order();
        boolean added = orderService.getOrder(order);
        if (added) {
        	System.out.println("Order added successfully!");
        }
        else {
        	System.out.println("Failed to add order.");
        	}
    }

    private static void updateOrder() throws SQLException, OrderNotFoundException {
        System.out.print("Enter Order ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter new Customer Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new Product Name: ");
        String product = scanner.nextLine();
        System.out.print("Enter new Quantity: ");
        int quantity = scanner.nextInt();

        Order order = new Order(id, name, product, quantity);
        boolean updated = orderService.updateOrder(order);
        if (updated) System.out.println("Order updated successfully");
        else System.out.println("Failed to update order.");
    }

    private static void deleteOrder() throws SQLException, OrderNotFoundException {
        System.out.print("Enter Order ID to delete: ");
        int id = scanner.nextInt();
        boolean deleted = orderService.deleteOrder(id);
        if (deleted) {System.out.println("Order deleted successfully");
        }
        else {System.out.println("Failed to delete order.");
        }
    }

    private static void getOrderById() throws  OrderNotFoundException, SQLException {
        System.out.print("Enter Order ID to search: ");
        int id = scanner.nextInt();
        Order order = orderService.getOrder(id);
        if (order != null) { 
        	System.out.println(order);
        	}
        else {
        	System.out.println("Order not found.");
        }
    }

    private static void getAllOrders() throws SQLException, OrderNotFoundException {
        List<Order> orders = orderService.getAllOrders();
        if (orders.isEmpty()) System.out.println("No orders found.");
        else orders.forEach(System.out::println);
    }
}

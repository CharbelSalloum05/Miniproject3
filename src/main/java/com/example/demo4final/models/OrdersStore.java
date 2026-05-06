package com.example.demo4final.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class OrdersStore {
    private final ObservableList<Order> orders = FXCollections.observableArrayList();

    public OrdersStore() {
        orders.addAll(
                new Order(1, "ENG-001", "Ali Hassan", "V8 Engine Block", 1, 3500.00, "Engine", "2025-01-15", true),
                new Order(2, "BRK-003", "Rami Khalil", "Disc Brake Kit", 2, 900.00, "Brakes", "2025-01-18", false),
                new Order(3, "INT-007", "Sara Ahmed", "Leather Seat Set", 1, 1200.00, "Interior", "2025-01-20", true)
        );
    }

    public ObservableList<Order> getOrdersList() {
        return orders;
    }

    public void addOrder(Order order) {
        if (order != null) orders.add(order);
    }

    public void deleteOrder(Order order) {
        if (order != null) orders.remove(order);
    }

    public void updateOrder(Order order, String partId, String customerName, String partName, Integer quantity,
                            Double price, String category, String orderDate, Boolean isPaid) {
        if (order != null) {
            order.setPartId(partId);
            order.setCustomerName(customerName);
            order.setPartName(partName);
            order.setQuantity(quantity);
            order.setPrice(price);
            order.setCategory(category);
            order.setOrderDate(orderDate);
            order.setIsPaid(isPaid);
        }
    }
}
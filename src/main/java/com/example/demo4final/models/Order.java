package com.example.demo4final.models;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.BooleanProperty;

public class Order {
    private final SimpleIntegerProperty id;
    private final SimpleStringProperty partId;
    private final SimpleStringProperty customerName;
    private final SimpleStringProperty partName;
    private final SimpleIntegerProperty quantity;
    private final SimpleDoubleProperty price;
    private final SimpleStringProperty category;
    private final SimpleStringProperty orderDate;
    private final SimpleBooleanProperty isPaid;

    public Order(Integer id, String partId, String customerName, String partName, Integer quantity, Double price,
                 String category, String orderDate, Boolean isPaid) {
        this.id = new SimpleIntegerProperty(id);
        this.partId = new SimpleStringProperty(partId);
        this.customerName = new SimpleStringProperty(customerName);
        this.partName = new SimpleStringProperty(partName);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.price = new SimpleDoubleProperty(price);
        this.category = new SimpleStringProperty(category);
        this.orderDate = new SimpleStringProperty(orderDate);
        this.isPaid = new SimpleBooleanProperty(isPaid);
    }

    // ID
    public int getId() {
        return id.get();
    }

    public void setId(int id) {
        this.id.set(id);
    }

    public IntegerProperty idProperty() {
        return this.id;
    }

    // Part ID
    public String getPartId() {
        return partId.get();
    }

    public void setPartId(String partId) {
        this.partId.set(partId);
    }

    public StringProperty partIdProperty() {
        return this.partId;
    }

    // Customer Name
    public String getCustomerName() {
        return customerName.get();
    }

    public void setCustomerName(String name) {
        this.customerName.set(name);
    }

    public StringProperty customerNameProperty() {
        return this.customerName;
    }

    // Part Name
    public String getPartName() {
        return partName.get();
    }

    public void setPartName(String part) {
        this.partName.set(part);
    }

    public StringProperty partNameProperty() {
        return this.partName;
    }

    // Quantity
    public int getQuantity() {
        return quantity.get();
    }

    public void setQuantity(int q) {
        this.quantity.set(q);
    }

    public IntegerProperty quantityProperty() {
        return this.quantity;
    }

    // Price
    public double getPrice() {
        return price.get();
    }

    public void setPrice(double p) {
        this.price.set(p);
    }

    public DoubleProperty priceProperty() {
        return this.price;
    }

    // Category
    public String getCategory() {
        return category.get();
    }

    public void setCategory(String category) {
        this.category.set(category);
    }

    public StringProperty categoryProperty() {
        return this.category;
    }

    // Order Date
    public String getOrderDate() {
        return orderDate.get();
    }

    public void setOrderDate(String orderDate) {
        this.orderDate.set(orderDate);
    }

    public StringProperty orderDateProperty() {
        return this.orderDate;
    }

    // IsPaid (true = Yes, false = No)
    public boolean getIsPaid() {
        return isPaid.get();
    }

    public void setIsPaid(boolean isPaid) {
        this.isPaid.set(isPaid);
    }

    public BooleanProperty isPaidProperty() {
        return this.isPaid;
    }

    // Helper method to get string representation
    public String getPaymentStatus() {
        return isPaid.get() ? "Yes" : "No";
    }
}
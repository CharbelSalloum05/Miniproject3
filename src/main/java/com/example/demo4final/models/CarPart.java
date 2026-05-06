package com.example.demo4final.models;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CarPart {
    private final StringProperty category;
    private final StringProperty name;
    private final StringProperty specifications;
    private final DoubleProperty price;
    private final StringProperty partId;
    private final IntegerProperty quantity;
    private final StringProperty manufacturer;
    private final BooleanProperty isOriginal;
    private final BooleanProperty isNew;

    public CarPart(String category, String name, String specifications, double price, String partId, int quantity, String manufacturer, boolean isOriginal, boolean isNew) {
        this.category = new SimpleStringProperty(category);
        this.name = new SimpleStringProperty(name);
        this.specifications = new SimpleStringProperty(specifications);
        this.price = new SimpleDoubleProperty(price);
        this.partId = new SimpleStringProperty(partId);
        this.quantity = new SimpleIntegerProperty(quantity);
        this.manufacturer = new SimpleStringProperty(manufacturer);
        this.isOriginal = new SimpleBooleanProperty(isOriginal);
        this.isNew = new SimpleBooleanProperty(isNew);
    }

    public String getCategory() {
        return (String)this.category.get();
    }

    public void setCategory(String category) {
        this.category.set(category);
    }

    public StringProperty categoryProperty() {
        return this.category;
    }

    public String getName() {
        return (String)this.name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return this.name;
    }

    public String getSpecifications() {
        return (String)this.specifications.get();
    }

    public void setSpecifications(String specifications) {
        this.specifications.set(specifications);
    }

    public StringProperty specificationsProperty() {
        return this.specifications;
    }

    public double getPrice() {
        return this.price.get();
    }

    public void setPrice(double price) {
        this.price.set(price);
    }

    public DoubleProperty priceProperty() {
        return this.price;
    }

    public String getPartId() {
        return (String)this.partId.get();
    }

    public void setPartId(String partId) {
        this.partId.set(partId);
    }

    public StringProperty partIdProperty() {
        return this.partId;
    }

    public int getQuantity() {
        return this.quantity.get();
    }

    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    public IntegerProperty quantityProperty() {
        return this.quantity;
    }

    public String getManufacturer() {
        return (String)this.manufacturer.get();
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer.set(manufacturer);
    }

    public StringProperty manufacturerProperty() {
        return this.manufacturer;
    }

    public boolean getIsOriginal() {
        return this.isOriginal.get();
    }

    public void setIsOriginal(boolean isOriginal) {
        this.isOriginal.set(isOriginal);
    }

    public BooleanProperty isOriginalProperty() {
        return this.isOriginal;
    }

    public String getConditionType() {
        return this.isOriginal.get() ? "Original" : "Copy";
    }

    public boolean getIsNew() {
        return this.isNew.get();
    }

    public void setIsNew(boolean isNew) {
        this.isNew.set(isNew);
    }

    public BooleanProperty isNewProperty() {
        return this.isNew;
    }

    public String getUsageStatus() {
        return this.isNew.get() ? "New" : "Used";
    }
}
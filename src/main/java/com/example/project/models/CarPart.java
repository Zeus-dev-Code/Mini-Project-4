package com.example.project.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class CarPart {
    private final SimpleStringProperty category;
    private final SimpleStringProperty name;
    private final SimpleStringProperty specifications;
    private final SimpleDoubleProperty price;
    private final SimpleStringProperty partId;
    private final SimpleIntegerProperty quantity;
    private final SimpleStringProperty manufacturer;
    private final SimpleBooleanProperty isOriginal;  // true = Original, false = Copy
    private final SimpleBooleanProperty isNew;       // true = New, false = Used

    public CarPart(String category, String name, String specifications,
                   Double price, String partId, Integer quantity, String manufacturer,
                   Boolean isOriginal, Boolean isNew) {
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

    // Name
    public String getName() {
        return name.get();
    }

    public void setName(String name) {
        this.name.set(name);
    }

    public StringProperty nameProperty() {
        return this.name;
    }

    // Specifications
    public String getSpecifications() {
        return specifications.get();
    }

    public void setSpecifications(String specifications) {
        this.specifications.set(specifications);
    }

    public StringProperty specificationsProperty() {
        return this.specifications;
    }

    // Price
    public double getPrice() {
        return price.get();
    }

    public void setPrice(double price) {
        this.price.set(price);
    }

    public DoubleProperty priceProperty() {
        return this.price;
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

    // Quantity
    public int getQuantity() {
        return quantity.get();
    }

    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    public IntegerProperty quantityProperty() {
        return this.quantity;
    }

    // Manufacturer
    public String getManufacturer() {
        return manufacturer.get();
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer.set(manufacturer);
    }

    public StringProperty manufacturerProperty() {
        return this.manufacturer;
    }

    // IsOriginal (true = Original, false = Copy)
    public boolean getIsOriginal() {
        return isOriginal.get();
    }

    public void setIsOriginal(boolean isOriginal) {
        this.isOriginal.set(isOriginal);
    }

    public BooleanProperty isOriginalProperty() {
        return this.isOriginal;
    }

    // Helper method to get string representation
    public String getConditionType() {
        return isOriginal.get() ? "Original" : "Copy";
    }

    // IsNew (true = New, false = Used)
    public boolean getIsNew() {
        return isNew.get();
    }

    public void setIsNew(boolean isNew) {
        this.isNew.set(isNew);
    }

    public BooleanProperty isNewProperty() {
        return this.isNew;
    }

    // Helper method to get string representation
    public String getUsageStatus() {
        return isNew.get() ? "New" : "Used";
    }
}
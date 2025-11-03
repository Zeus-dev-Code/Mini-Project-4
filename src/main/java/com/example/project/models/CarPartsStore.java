package com.example.project.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CarPartsStore {
    private final ObservableList<CarPart> carParts = FXCollections.observableArrayList();

    public CarPartsStore() {
        this.carParts.addAll(
                new CarPart("Engine", "V8 Engine Block", "5.0L 450HP", 3500.00, "ENG-001", 5, "Ford", true, true),
                new CarPart("Transmission", "Automatic Gearbox", "6-Speed CVT", 2200.00, "TRN-002", 3, "Honda", true, false),
                new CarPart("Brakes", "Disc Brake Kit", "Ceramic 14-inch", 450.00, "BRK-003", 12, "Brembo", false, true),
                new CarPart("Suspension", "Coilover Shocks", "Adjustable Dampening", 800.00, "SUS-004", 8, "KYB", true, true),
                new CarPart("Electrical", "Alternator", "150A 12V", 250.00, "ELC-005", 15, "Bosch", false, false),
                new CarPart("Body", "Front Bumper", "OEM Replacement", 350.00, "BDY-006", 6, "Toyota", true, true),
                new CarPart("Interior", "Leather Seat Set", "Premium Grade", 1200.00, "INT-007", 4, "Recaro", false, true)
        );
    }

    public ObservableList<CarPart> getCarPartsList() {
        return carParts;
    }

    public void addCarPart(CarPart carPart) {
        if(carPart != null)
            this.carParts.add(carPart);
    }

    public void deleteCarPart(CarPart carPart) {
        if(carPart != null)
            this.carParts.remove(carPart);
    }

    public void updateCarPart(CarPart carPart, String category, String name, String specifications,
                              Double price, String partId, Integer quantity, String manufacturer,
                              Boolean isOriginal, Boolean isNew) {
        if(carPart != null) {
            carPart.setCategory(category);
            carPart.setName(name);
            carPart.setSpecifications(specifications);
            carPart.setPrice(price);
            carPart.setPartId(partId);
            carPart.setQuantity(quantity);
            carPart.setManufacturer(manufacturer);
            carPart.setIsOriginal(isOriginal);
            carPart.setIsNew(isNew);
        }
    }
}
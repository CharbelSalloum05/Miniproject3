package com.example.demo4final.models;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CarPartsStore {
    private final ObservableList<CarPart> carParts = FXCollections.observableArrayList();

    public CarPartsStore() {
        this.carParts.addAll(new CarPart[]{new CarPart("Engine", "V8 Engine Block", "5.0L 450HP", (double)3500.0F, "ENG-001", 5, "Ford", true, true), new CarPart("Transmission", "Automatic Gearbox", "6-Speed CVT", (double)2200.0F, "TRN-002", 3, "Honda", true, false), new CarPart("Brakes", "Disc Brake Kit", "Ceramic 14-inch", (double)450.0F, "BRK-003", 12, "Brembo", false, true), new CarPart("Suspension", "Coilover Shocks", "Adjustable Dampening", (double)800.0F, "SUS-004", 8, "KYB", true, true), new CarPart("Electrical", "Alternator", "150A 12V", (double)250.0F, "ELC-005", 15, "Bosch", false, false), new CarPart("Body", "Front Bumper", "OEM Replacement", (double)350.0F, "BDY-006", 6, "Toyota", true, true), new CarPart("Interior", "Leather Seat Set", "Premium Grade", (double)1200.0F, "INT-007", 4, "Recaro", false, true)});
    }

    public ObservableList<CarPart> getCarPartsList() {
        return this.carParts;
    }

    public void addCarPart(CarPart carPart) {
        if (carPart != null) {
            this.carParts.add(carPart);
        }

    }

    public void deleteCarPart(CarPart carPart) {
        if (carPart != null) {
            this.carParts.remove(carPart);
        }

    }

    public void updateCarPart(CarPart carPart, String category, String name, String specifications, double price, String partId, int quantity, String manufacturer, boolean isOriginal, boolean isNew) {
        if (carPart != null) {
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
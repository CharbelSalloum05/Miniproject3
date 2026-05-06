package com.example.demo4final.controllers;

import com.example.demo4final.models.CarPart;
import com.example.demo4final.models.CarPartsStore;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.Node;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class CarPartsController {
    @FXML
    private ComboBox<String> categoryComboBox;
    @FXML
    private TextField nameFld;
    @FXML
    private TextField specificationsFld;
    @FXML
    private TextField priceFld;
    @FXML
    private TextField partIdFld;
    @FXML
    private TextField quantityFld;
    @FXML
    private TextField manufacturerFld;
    @FXML
    private RadioButton originalRadio;
    @FXML
    private RadioButton copyRadio;
    @FXML
    private ToggleGroup conditionGroup;
    @FXML
    private RadioButton newRadio;
    @FXML
    private RadioButton usedRadio;
    @FXML
    private ToggleGroup usageGroup;
    @FXML
    private TableView<CarPart> carPartsTable;
    @FXML
    private TableColumn<CarPart, String> categoryCol;
    @FXML
    private TableColumn<CarPart, String> nameCol;
    @FXML
    private TableColumn<CarPart, String> specificationsCol;
    @FXML
    private TableColumn<CarPart, Double> priceCol;
    @FXML
    private TableColumn<CarPart, String> partIdCol;
    @FXML
    private TableColumn<CarPart, Integer> quantityCol;
    @FXML
    private TableColumn<CarPart, String> manufacturerCol;
    @FXML
    private TableColumn<CarPart, String> conditionCol;
    @FXML
    private TableColumn<CarPart, String> usageCol;
    @FXML
    private Text errorMsg;
    private final CarPartsStore carPartsStore = new CarPartsStore();

    private String getCategoryPrefix(String category) {
        switch (category) {
            case "Engine" -> {
                return "ENG-";
            }
            case "Transmission" -> {
                return "TRN-";
            }
            case "Brakes" -> {
                return "BRK-";
            }
            case "Suspension" -> {
                return "SUS-";
            }
            case "Electrical" -> {
                return "ELC-";
            }
            case "Body" -> {
                return "BDY-";
            }
            case "Interior" -> {
                return "INT-";
            }
            default -> {
                return "";
            }
        }
    }

    @FXML
    public void initialize() {
        this.categoryComboBox.getItems().addAll(new String[]{"Engine", "Transmission", "Brakes", "Suspension", "Electrical", "Body", "Interior"});
        this.categoryComboBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                String prefix = this.getCategoryPrefix(newVal);
                String currentText = this.partIdFld.getText();
                if (currentText.isEmpty() || currentText.matches("[A-Z]{3}-.*")) {
                    this.partIdFld.setText(prefix);
                    this.partIdFld.positionCaret(prefix.length());
                }
            }

        });
        this.partIdFld.textProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null && !newVal.isEmpty()) {
                String category = (String)this.categoryComboBox.getValue();
                if (category != null) {
                    String prefix = this.getCategoryPrefix(category);
                    if (!newVal.startsWith(prefix)) {
                        this.partIdFld.setText(prefix);
                        this.partIdFld.positionCaret(prefix.length());
                        return;
                    }

                    String numberPart = newVal.substring(prefix.length());
                    numberPart = numberPart.replaceAll("[^0-9]", "");
                    if (numberPart.length() > 3) {
                        numberPart = numberPart.substring(0, 3);
                    }

                    String validText = prefix + numberPart;
                    if (!newVal.equals(validText)) {
                        this.partIdFld.setText(validText);
                        this.partIdFld.positionCaret(validText.length());
                    }
                }
            }

        });
        this.conditionGroup = new ToggleGroup();
        this.originalRadio.setToggleGroup(this.conditionGroup);
        this.copyRadio.setToggleGroup(this.conditionGroup);
        this.usageGroup = new ToggleGroup();
        this.newRadio.setToggleGroup(this.usageGroup);
        this.usedRadio.setToggleGroup(this.usageGroup);
        this.categoryCol.setCellValueFactory(new PropertyValueFactory("category"));
        this.nameCol.setCellValueFactory(new PropertyValueFactory("name"));
        this.specificationsCol.setCellValueFactory(new PropertyValueFactory("specifications"));
        this.priceCol.setCellValueFactory(new PropertyValueFactory("price"));
        this.partIdCol.setCellValueFactory(new PropertyValueFactory("partId"));
        this.quantityCol.setCellValueFactory(new PropertyValueFactory("quantity"));
        this.manufacturerCol.setCellValueFactory(new PropertyValueFactory("manufacturer"));
        this.conditionCol.setCellValueFactory((cellData) -> new SimpleStringProperty(((CarPart)cellData.getValue()).getConditionType()));
        this.usageCol.setCellValueFactory((cellData) -> new SimpleStringProperty(((CarPart)cellData.getValue()).getUsageStatus()));
        this.carPartsTable.setItems(this.carPartsStore.getCarPartsList());
        this.carPartsTable.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                this.populateFields(newVal);
            }

        });
    }

    private void populateFields(CarPart carPart) {
        this.categoryComboBox.setValue(carPart.getCategory());
        this.nameFld.setText(carPart.getName());
        this.specificationsFld.setText(carPart.getSpecifications());
        this.priceFld.setText(String.valueOf(carPart.getPrice()));
        this.partIdFld.setText(carPart.getPartId());
        this.quantityFld.setText(String.valueOf(carPart.getQuantity()));
        this.manufacturerFld.setText(carPart.getManufacturer());
        if (carPart.getIsOriginal()) {
            this.originalRadio.setSelected(true);
        } else {
            this.copyRadio.setSelected(true);
        }

        if (carPart.getIsNew()) {
            this.newRadio.setSelected(true);
        } else {
            this.usedRadio.setSelected(true);
        }

    }

    private void clearFields() {
        this.categoryComboBox.setValue((String) null);
        this.nameFld.clear();
        this.specificationsFld.clear();
        this.priceFld.clear();
        this.partIdFld.clear();
        this.partIdFld.setEditable(true);
        this.quantityFld.clear();
        this.manufacturerFld.clear();
        this.conditionGroup.selectToggle((Toggle)null);
        this.usageGroup.selectToggle((Toggle)null);
        this.errorMsg.setText("");
        this.carPartsTable.getSelectionModel().clearSelection();
    }

    @FXML
    void addCarPart(ActionEvent event) {
        StringBuilder errors = new StringBuilder();
        String category = (String)this.categoryComboBox.getValue();
        String name = this.nameFld.getText().trim();
        String specifications = this.specificationsFld.getText().trim();
        String partId = this.partIdFld.getText().trim();
        String manufacturer = this.manufacturerFld.getText().trim();
        if (category == null || category.isEmpty()) {
            errors.append("Error: Category is required\n");
        }

        if (name.isEmpty()) {
            errors.append("Error: Name is required\n");
        }

        if (specifications.isEmpty()) {
            errors.append("Error: Specifications are required\n");
        }

        if (partId.isEmpty()) {
            errors.append("Error: Part ID is required\n");
        } else {
            String prefix = this.getCategoryPrefix(category != null ? category : "");
            if (!partId.matches(prefix + "\\d{3}")) {
                errors.append("Error: Part ID must be in format " + prefix + "XXX (3 digits)\n");
            }
        }

        if (manufacturer.isEmpty()) {
            errors.append("Error: Manufacturer is required\n");
        }

        double price = (double)0.0F;

        try {
            price = Double.parseDouble(this.priceFld.getText());
            if (price < (double)0.0F) {
                errors.append("Error: Price cannot be negative\n");
            }
        } catch (NumberFormatException var14) {
            errors.append("Error: Invalid price value\n");
        }

        int quantity = 0;

        try {
            quantity = Integer.parseInt(this.quantityFld.getText());
            if (quantity < 0) {
                errors.append("Error: Quantity cannot be negative\n");
            }
        } catch (NumberFormatException var13) {
            errors.append("Error: Invalid quantity value\n");
        }

        if (this.conditionGroup.getSelectedToggle() == null) {
            errors.append("Error: Condition (Original/Copy) is required\n");
        }

        if (this.usageGroup.getSelectedToggle() == null) {
            errors.append("Error: Usage status (New/Used) is required\n");
        }

        if (errors.length() > 0) {
            this.errorMsg.setText(errors.toString());
        } else {
            boolean isOriginal = this.originalRadio.isSelected();
            boolean isNew = this.newRadio.isSelected();
            this.carPartsStore.addCarPart(new CarPart(category, name, specifications, price, partId, quantity, manufacturer, isOriginal, isNew));
            this.clearFields();
        }

    }

    @FXML
    void updateCarPart(ActionEvent event) {
        CarPart selected = (CarPart)this.carPartsTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            this.errorMsg.setText("Error: Please select a car part to update");
        } else {
            StringBuilder errors = new StringBuilder();
            String category = (String)this.categoryComboBox.getValue();
            String name = this.nameFld.getText().trim();
            String specifications = this.specificationsFld.getText().trim();
            String partId = this.partIdFld.getText().trim();
            String manufacturer = this.manufacturerFld.getText().trim();
            if (category == null || category.isEmpty()) {
                errors.append("Error: Category is required\n");
            }

            if (name.isEmpty()) {
                errors.append("Error: Name is required\n");
            }

            if (specifications.isEmpty()) {
                errors.append("Error: Specifications are required\n");
            }

            if (partId.isEmpty()) {
                errors.append("Error: Part ID is required\n");
            } else {
                String prefix = this.getCategoryPrefix(category != null ? category : "");
                if (!partId.matches(prefix + "\\d{3}")) {
                    errors.append("Error: Part ID must be in format " + prefix + "XXX (3 digits)\n");
                }
            }

            if (manufacturer.isEmpty()) {
                errors.append("Error: Manufacturer is required\n");
            }

            double price = (double)0.0F;

            try {
                price = Double.parseDouble(this.priceFld.getText());
                if (price < (double)0.0F) {
                    errors.append("Error: Price cannot be negative\n");
                }
            } catch (NumberFormatException var15) {
                errors.append("Error: Invalid price value\n");
            }

            int quantity = 0;

            try {
                quantity = Integer.parseInt(this.quantityFld.getText());
                if (quantity < 0) {
                    errors.append("Error: Quantity cannot be negative\n");
                }
            } catch (NumberFormatException var14) {
                errors.append("Error: Invalid quantity value\n");
            }

            if (this.conditionGroup.getSelectedToggle() == null) {
                errors.append("Error: Condition (Original/Copy) is required\n");
            }

            if (this.usageGroup.getSelectedToggle() == null) {
                errors.append("Error: Usage status (New/Used) is required\n");
            }

            if (errors.length() > 0) {
                this.errorMsg.setText(errors.toString());
            } else {
                boolean isOriginal = this.originalRadio.isSelected();
                boolean isNew = this.newRadio.isSelected();
                this.carPartsStore.updateCarPart(selected, category, name, specifications, price, partId, quantity, manufacturer, isOriginal, isNew);
                this.errorMsg.setText("");
            }

        }
    }

    @FXML
    void deleteCarPart(ActionEvent event) {
        CarPart selected = (CarPart)this.carPartsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            this.carPartsStore.deleteCarPart(selected);
            this.clearFields();
        } else {
            this.errorMsg.setText("Error: Please select a car part to delete");
        }

    }

    @FXML
    void clearForm(ActionEvent event) {
        this.clearFields();
    }


    @FXML
    void goBack(ActionEvent event) {
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();
    }
}

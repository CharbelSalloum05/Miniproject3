package com.example.demo4final.controllers;

import com.example.demo4final.models.Order;
import com.example.demo4final.models.OrdersStore;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.Node;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class OrderController {
    @FXML private TableView<Order> ordersTable;
    @FXML private TableColumn<Order, Number> idCol;
    @FXML private TableColumn<Order, String> partIdCol;
    @FXML private TableColumn<Order, String> customerCol;
    @FXML private TableColumn<Order, String> partCol;
    @FXML private TableColumn<Order, Number> quantityCol;
    @FXML private TableColumn<Order, Number> priceCol;
    @FXML private TableColumn<Order, String> categoryCol;
    @FXML private TableColumn<Order, String> orderDateCol;
    @FXML private TableColumn<Order, String> paidCol;

    @FXML private TextField partIdFld;
    @FXML private TextField customerFld;
    @FXML private TextField partFld;
    @FXML private TextField quantityFld;
    @FXML private TextField priceFld;
    @FXML private ComboBox<String> categoryComboBox;
    @FXML private DatePicker orderDatePicker;
    @FXML private RadioButton yesRadio;
    @FXML private RadioButton noRadio;
    @FXML private ToggleGroup paidGroup;

    @FXML private Button addBtn;
    @FXML private Button updateBtn;
    @FXML private Button deleteBtn;
    @FXML private Button clearBtn;

    @FXML private Text errorMsg;

    private final OrdersStore ordersStore = new OrdersStore();
    private String currentPrefix = "";

    @FXML
    public void initialize() {
        // Initialize Category ComboBox
        categoryComboBox.getItems().addAll(
                "Engine", "Transmission", "Brakes", "Suspension",
                "Electrical", "Body", "Interior"
        );

        // Initialize ToggleGroup for RadioButtons
        paidGroup = new ToggleGroup();
        yesRadio.setToggleGroup(paidGroup);
        noRadio.setToggleGroup(paidGroup);

        // Add listener to categoryComboBox to auto-fill Part ID prefix
        categoryComboBox.setOnAction(event -> {
            String selectedCategory = categoryComboBox.getValue();
            if (selectedCategory != null) {
                currentPrefix = getCategoryPrefix(selectedCategory);
                partIdFld.setText(currentPrefix);
                partIdFld.positionCaret(partIdFld.getText().length());
            }
        });

        // Add text change listener to Part ID field to enforce format
        partIdFld.textProperty().addListener((observable, oldValue, newValue) -> {
            if (!newValue.isEmpty()) {
                // If user tries to delete the prefix, restore it
                if (!newValue.startsWith(currentPrefix)) {
                    partIdFld.setText(currentPrefix);
                    partIdFld.positionCaret(partIdFld.getText().length());
                }
                // If user enters more than prefix + 3 digits, truncate
                else if (newValue.length() > currentPrefix.length() + 3) {
                    partIdFld.setText(newValue.substring(0, currentPrefix.length() + 3));
                    partIdFld.positionCaret(partIdFld.getText().length());
                }
                // Only allow digits after the prefix
                else if (newValue.length() > currentPrefix.length()) {
                    String afterPrefix = newValue.substring(currentPrefix.length());
                    if (!afterPrefix.matches("\\d*")) {
                        partIdFld.setText(oldValue);
                    }
                }
            }
        });

        // Set up table columns
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        partIdCol.setCellValueFactory(new PropertyValueFactory<>("partId"));
        customerCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        partCol.setCellValueFactory(new PropertyValueFactory<>("partName"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        orderDateCol.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        paidCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getPaymentStatus()));

        ObservableList<Order> orders = ordersStore.getOrdersList();
        ordersTable.setItems(orders);

        // Selection listener to populate fields when a row is selected
        ordersTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                categoryComboBox.setValue(newSel.getCategory());
                currentPrefix = getCategoryPrefix(newSel.getCategory());
                partIdFld.setText(newSel.getPartId());
                customerFld.setText(newSel.getCustomerName());
                partFld.setText(newSel.getPartName());
                quantityFld.setText(String.valueOf(newSel.getQuantity()));
                priceFld.setText(String.valueOf(newSel.getPrice()));

                // Set DatePicker value
                if(newSel.getOrderDate() != null && !newSel.getOrderDate().isEmpty()) {
                    orderDatePicker.setValue(java.time.LocalDate.parse(newSel.getOrderDate()));
                }

                // Set radio buttons based on boolean value
                if(newSel.getIsPaid()) {
                    yesRadio.setSelected(true);
                } else {
                    noRadio.setSelected(true);
                }
            }
        });
    }

    // Helper method to get prefix based on category
    private String getCategoryPrefix(String category) {
        switch (category) {
            case "Engine":
                return "ENG-";
            case "Transmission":
                return "TRN-";
            case "Brakes":
                return "BRK-";
            case "Suspension":
                return "SUS-";
            case "Electrical":
                return "ELC-";
            case "Body":
                return "BDY-";
            case "Interior":
                return "INT-";
            default:
                return "";
        }
    }

    @FXML
    void addOrder(ActionEvent event) {
        String error = "";
        boolean isValid = true;

        String category = categoryComboBox.getValue();
        if(category == null || category.isEmpty()) {
            error += "Error: Category is required\n";
            isValid = false;
        }

        String partId = partIdFld.getText();
        if(partId.isEmpty() || partId.equals(currentPrefix)) {
            error += "Error: Part ID is required (must include 3 digits)\n";
            isValid = false;
        } else if (partId.length() != currentPrefix.length() + 3) {
            error += "Error: Part ID must have exactly 3 digits after prefix\n";
            isValid = false;
        } else if (!partId.startsWith(currentPrefix)) {
            error += "Error: Part ID must start with " + currentPrefix + "\n";
            isValid = false;
        }

        String customer = customerFld.getText();
        if(customer.isEmpty()) {
            error += "Error: Customer name is required\n";
            isValid = false;
        }

        String part = partFld.getText();
        if(part.isEmpty()) {
            error += "Error: Part name is required\n";
            isValid = false;
        }

        Integer quantity = null;
        if(quantityFld.getText().isEmpty()) {
            error += "Error: Quantity is required\n";
            isValid = false;
        }
        else {
            try {
                quantity = Integer.parseInt(quantityFld.getText());
                if(quantity < 0) {
                    error += "Error: Quantity cannot be negative\n";
                    isValid = false;
                }
            } catch(NumberFormatException ex) {
                error += "Error: Invalid quantity value!\n";
                isValid = false;
            }
        }

        Double price = null;
        if(priceFld.getText().isEmpty()) {
            error += "Error: Price is required\n";
            isValid = false;
        }
        else {
            try {
                price = Double.parseDouble(priceFld.getText());
                if(price < 0) {
                    error += "Error: Price cannot be negative\n";
                    isValid = false;
                }
            } catch(NumberFormatException ex) {
                error += "Error: Invalid price value!\n";
                isValid = false;
            }
        }

        String orderDate = "";
        if(orderDatePicker.getValue() == null) {
            error += "Error: Order date is required\n";
            isValid = false;
        } else {
            orderDate = orderDatePicker.getValue().toString();
        }

        // Validate paid radio buttons
        if(paidGroup.getSelectedToggle() == null) {
            error += "Error: Payment status (Yes/No) is required\n";
            isValid = false;
        }

        if(isValid) {
            Boolean isPaid = yesRadio.isSelected();
            int newId = ordersStore.getOrdersList().size() + 1;
            ordersStore.addOrder(new Order(newId, partId, customer, part, quantity, price, category, orderDate, isPaid));

            // Clear all fields
            clearFields();
            errorMsg.setText("");
        }
        else {
            errorMsg.setText(error);
        }
    }

    @FXML
    void deleteOrder(ActionEvent event) {
        Order selectedOrder = ordersTable.getSelectionModel().getSelectedItem();

        if(selectedOrder != null) {
            ordersStore.deleteOrder(selectedOrder);

            // Clear fields after deletion
            clearFields();
        }
    }

    @FXML
    void updateOrder(ActionEvent event) {
        Order selectedOrder = ordersTable.getSelectionModel().getSelectedItem();

        if(selectedOrder != null) {
            String error = "";
            boolean isValid = true;

            String category = categoryComboBox.getValue();
            if(category == null || category.isEmpty()) {
                error += "Error: Category is required!\n";
                isValid = false;
            }

            String partId = partIdFld.getText();
            if(partId.isEmpty() || partId.equals(currentPrefix)) {
                error += "Error: Part ID is required (must include 3 digits)!\n";
                isValid = false;
            } else if (partId.length() != currentPrefix.length() + 3) {
                error += "Error: Part ID must have exactly 3 digits after prefix!\n";
                isValid = false;
            } else if (!partId.startsWith(currentPrefix)) {
                error += "Error: Part ID must start with " + currentPrefix + "!\n";
                isValid = false;
            }

            String customer = customerFld.getText();
            if(customer.isEmpty()) {
                error += "Error: Customer name is required!\n";
                isValid = false;
            }

            String part = partFld.getText();
            if(part.isEmpty()) {
                error += "Error: Part name is required!\n";
                isValid = false;
            }

            Integer quantity = null;
            if(quantityFld.getText().isEmpty()) {
                error += "Error: Quantity is required!\n";
                isValid = false;
            }
            else {
                try {
                    quantity = Integer.parseInt(quantityFld.getText());
                    if(quantity < 0) {
                        error += "Error: Quantity cannot be negative!\n";
                        isValid = false;
                    }
                } catch(NumberFormatException ex) {
                    error += "Error: Invalid quantity value!\n";
                    isValid = false;
                }
            }

            Double price = null;
            if(priceFld.getText().isEmpty()) {
                error += "Error: Price is required!\n";
                isValid = false;
            }
            else {
                try {
                    price = Double.parseDouble(priceFld.getText());
                    if(price < 0) {
                        error += "Error: Price cannot be negative!\n";
                        isValid = false;
                    }
                } catch(NumberFormatException ex) {
                    error += "Error: Invalid price value!\n";
                    isValid = false;
                }
            }

            String orderDate = "";
            if(orderDatePicker.getValue() == null) {
                error += "Error: Order date is required!\n";
                isValid = false;
            } else {
                orderDate = orderDatePicker.getValue().toString();
            }

            // Validate paid radio buttons
            if(paidGroup.getSelectedToggle() == null) {
                error += "Error: Payment status (Yes/No) is required!\n";
                isValid = false;
            }

            if(isValid) {
                Boolean isPaid = yesRadio.isSelected();
                ordersStore.updateOrder(selectedOrder, partId, customer, part, quantity, price, category, orderDate, isPaid);
                errorMsg.setText("");
            }
            else {
                errorMsg.setText(error);
            }
        }
    }

    @FXML
    void clearForm(ActionEvent event) {
        clearFields();
        ordersTable.getSelectionModel().clearSelection();
    }

    private void clearFields() {
        partIdFld.setText("");
        customerFld.setText("");
        partFld.setText("");
        quantityFld.setText("");
        priceFld.setText("");
        categoryComboBox.setValue(null);
        orderDatePicker.setValue(null);
        paidGroup.selectToggle(null);
        currentPrefix = "";
        errorMsg.setText("");
    }


    @FXML
    void goBack(ActionEvent event) {
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();
    }
}

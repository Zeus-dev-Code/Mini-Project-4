package com.example.project.controllers;

import com.example.project.models.CarPart;
import com.example.project.models.CarPartsStore;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

public class CarPartsController {

    @FXML
    private Button addBtn;

    @FXML
    private TableColumn<CarPart, SimpleStringProperty> categoryCol;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private TableColumn<CarPart, SimpleStringProperty> nameCol;

    @FXML
    private TextField nameFld;

    @FXML
    private TableColumn<CarPart, SimpleStringProperty> specificationsCol;

    @FXML
    private TextField specificationsFld;

    @FXML
    private TableColumn<CarPart, SimpleDoubleProperty> priceCol;

    @FXML
    private TextField priceFld;

    @FXML
    private TableColumn<CarPart, SimpleStringProperty> partIdCol;

    @FXML
    private TextField partIdFld;

    @FXML
    private TableColumn<CarPart, SimpleIntegerProperty> quantityCol;

    @FXML
    private TextField quantityFld;

    @FXML
    private TableColumn<CarPart, SimpleStringProperty> manufacturerCol;

    @FXML
    private TextField manufacturerFld;

    @FXML
    private TableColumn<CarPart, String> conditionCol;

    @FXML
    private RadioButton originalRadio;

    @FXML
    private RadioButton copyRadio;

    @FXML
    private ToggleGroup conditionGroup;

    @FXML
    private TableColumn<CarPart, String> usageCol;

    @FXML
    private RadioButton newRadio;

    @FXML
    private RadioButton usedRadio;

    @FXML
    private ToggleGroup usageGroup;

    @FXML
    private Button deleteBtn;

    @FXML
    private Button updateBtn;

    @FXML
    private TableView<CarPart> carPartsTable;

    @FXML
    private Text errorMsg;

    private final CarPartsStore carPartsStore = new CarPartsStore();

    @FXML
    public void initialize() {
        // Initialize Category ComboBox
        categoryComboBox.getItems().addAll(
                "Engine", "Transmission", "Brakes", "Suspension",
                "Electrical", "Body", "Interior"
        );

        // Initialize ToggleGroups for RadioButtons
        conditionGroup = new ToggleGroup();
        originalRadio.setToggleGroup(conditionGroup);
        copyRadio.setToggleGroup(conditionGroup);

        usageGroup = new ToggleGroup();
        newRadio.setToggleGroup(usageGroup);
        usedRadio.setToggleGroup(usageGroup);

        // Set up table columns
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        specificationsCol.setCellValueFactory(new PropertyValueFactory<>("specifications"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        partIdCol.setCellValueFactory(new PropertyValueFactory<>("partId"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        manufacturerCol.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        conditionCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getConditionType()));
        usageCol.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getUsageStatus()));

        ObservableList<CarPart> carParts = carPartsStore.getCarPartsList();
        carPartsTable.setItems(carParts);

        // Selection listener to populate fields when a row is selected
        carPartsTable.getSelectionModel().selectedItemProperty().addListener(evt -> {
            CarPart selectedCarPart = carPartsTable.getSelectionModel().getSelectedItem();
            if(selectedCarPart != null) {
                categoryComboBox.setValue(selectedCarPart.getCategory());
                nameFld.setText(selectedCarPart.getName());
                specificationsFld.setText(selectedCarPart.getSpecifications());
                priceFld.setText(Double.toString(selectedCarPart.getPrice()));
                partIdFld.setText(selectedCarPart.getPartId());
                quantityFld.setText(Integer.toString(selectedCarPart.getQuantity()));
                manufacturerFld.setText(selectedCarPart.getManufacturer());

                // Set radio buttons based on boolean values
                if(selectedCarPart.getIsOriginal()) {
                    originalRadio.setSelected(true);
                } else {
                    copyRadio.setSelected(true);
                }

                if(selectedCarPart.getIsNew()) {
                    newRadio.setSelected(true);
                } else {
                    usedRadio.setSelected(true);
                }
            }
        });
    }

    @FXML
    void addCarPart(ActionEvent event) {
        String error = "";
        boolean isValid = true;

        String category = categoryComboBox.getValue();
        if(category == null || category.isEmpty()) {
            error += "Error: Category is required\n";
            isValid = false;
        }

        String name = nameFld.getText();
        if(name.isEmpty()) {
            error += "Error: Name is required\n";
            isValid = false;
        }

        String specifications = specificationsFld.getText();
        if(specifications.isEmpty()) {
            error += "Error: Specifications are required\n";
            isValid = false;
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

        String partId = partIdFld.getText();
        if(partId.isEmpty()) {
            error += "Error: Part ID is required\n";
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

        String manufacturer = manufacturerFld.getText();
        if(manufacturer.isEmpty()) {
            error += "Error: Manufacturer is required\n";
            isValid = false;
        }

        // Validate condition radio buttons
        if(conditionGroup.getSelectedToggle() == null) {
            error += "Error: Condition (Original/Copy) is required\n";
            isValid = false;
        }

        // Validate usage radio buttons
        if(usageGroup.getSelectedToggle() == null) {
            error += "Error: Usage status (New/Used) is required\n";
            isValid = false;
        }

        if(isValid) {
            Boolean isOriginal = originalRadio.isSelected();
            Boolean isNew = newRadio.isSelected();

            carPartsStore.addCarPart(new CarPart(category, name, specifications,
                    price, partId, quantity, manufacturer,
                    isOriginal, isNew));

            // Clear all fields
            categoryComboBox.setValue(null);
            nameFld.setText("");
            specificationsFld.setText("");
            priceFld.setText("");
            partIdFld.setText("");
            quantityFld.setText("");
            manufacturerFld.setText("");
            conditionGroup.selectToggle(null);
            usageGroup.selectToggle(null);
            errorMsg.setText("");
        }
        else {
            errorMsg.setText(error);
        }
    }

    @FXML
    void deleteCarPart(ActionEvent event) {
        CarPart selectedCarPart = carPartsTable.getSelectionModel().getSelectedItem();

        if(selectedCarPart != null) {
            carPartsStore.deleteCarPart(selectedCarPart);

            // Clear fields after deletion
            categoryComboBox.setValue(null);
            nameFld.setText("");
            specificationsFld.setText("");
            priceFld.setText("");
            partIdFld.setText("");
            quantityFld.setText("");
            manufacturerFld.setText("");
            conditionGroup.selectToggle(null);
            usageGroup.selectToggle(null);
        }
    }

    @FXML
    void updateCarPart(ActionEvent event) {
        CarPart selectedCarPart = carPartsTable.getSelectionModel().getSelectedItem();

        if(selectedCarPart != null) {
            String error = "";
            boolean isValid = true;

            String category = categoryComboBox.getValue();
            if(category == null || category.isEmpty()) {
                error += "Error: Category is required!\n";
                isValid = false;
            }

            String name = nameFld.getText();
            if(name.isEmpty()) {
                error += "Error: Name is required!\n";
                isValid = false;
            }

            String specifications = specificationsFld.getText();
            if(specifications.isEmpty()) {
                error += "Error: Specifications are required!\n";
                isValid = false;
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

            String partId = partIdFld.getText();
            if(partId.isEmpty()) {
                error += "Error: Part ID is required!\n";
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

            String manufacturer = manufacturerFld.getText();
            if(manufacturer.isEmpty()) {
                error += "Error: Manufacturer is required!\n";
                isValid = false;
            }

            // Validate condition radio buttons
            if(conditionGroup.getSelectedToggle() == null) {
                error += "Error: Condition (Original/Copy) is required!\n";
                isValid = false;
            }

            // Validate usage radio buttons
            if(usageGroup.getSelectedToggle() == null) {
                error += "Error: Usage status (New/Used) is required!\n";
                isValid = false;
            }

            if(isValid) {
                Boolean isOriginal = originalRadio.isSelected();
                Boolean isNew = newRadio.isSelected();

                carPartsStore.updateCarPart(selectedCarPart, category, name, specifications,
                        price, partId, quantity, manufacturer,
                        isOriginal, isNew);
                errorMsg.setText("");
            }
            else {
                errorMsg.setText(error);
            }
        }
    }
}
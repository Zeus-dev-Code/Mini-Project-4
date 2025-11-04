package com.example.demo4.controllers;

import com.example.demo4.models.Person;
import com.example.demo4.models.PersonsStore;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

public class PersonsController {

    @FXML
    private Button addBtn;

    @FXML
    private TableColumn<Person, SimpleStringProperty> addressCol;

    @FXML
    private TextField addressFld;

    @FXML
    private TableColumn<Person, SimpleIntegerProperty> ageCol;

    @FXML
    private TextField ageFld;

    @FXML
    private Button deleteBtn;

    @FXML
    private TableColumn<Person, SimpleStringProperty> nameCol;

    @FXML
    private TextField nameFld;

    @FXML
    private TableView<Person> personsTable;

    @FXML
    private Button updateBtn;

    @FXML
    private Text errorMsg;

    private final PersonsStore personStore = new PersonsStore();

    @FXML
    public void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));
        addressCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        ObservableList<Person> persons = personStore.getPersonsList();
        personsTable.setItems(persons);

        personsTable.getSelectionModel().selectedItemProperty().addListener(evt -> {
            Person selectedPerson = personsTable.getSelectionModel().getSelectedItem();
            if(selectedPerson != null) {
                nameFld.setText(selectedPerson.getName());
                ageFld.setText(Integer.toString(selectedPerson.getAge()));
                addressFld.setText(selectedPerson.getAddress());
            }
        });

    }

    @FXML
    void addPerson(ActionEvent event) {
        String error = "";
        boolean isValid = true;

        String name = nameFld.getText();
        if(name.isEmpty()) {
            error += "Error: Name is required\n";
            isValid = false;
        }

        Integer age = null;
        if(ageFld.getText().isEmpty()) {
            error += "Error: Age is required\n";
            isValid = false;
        }
        else try {
            age = Integer.parseInt(ageFld.getText());
        }catch(NumberFormatException ex){
            error += "Error: Invalid age value!\n";
            isValid = false;
        }

        String address = addressFld.getText();
        if(address.isEmpty()) {
            error += "Error: Address is required\n";
            isValid = false;
        }

        if(isValid) {
            personStore.addPerson(new Person(name, age, address));

            nameFld.setText("");
            ageFld.setText("");
            addressFld.setText("");
            errorMsg.setText("");
        }
        else
            errorMsg.setText(error);

    }

    @FXML
    void deletePerson(ActionEvent event) {
        Person selectedPerson = personsTable.getSelectionModel().getSelectedItem();

        if(selectedPerson != null) {
            personStore.deletePerson(selectedPerson);

        }
    }

    @FXML
    void updatePerson(ActionEvent event) {

        Person selectedPerson = personsTable.getSelectionModel().getSelectedItem();

        if(selectedPerson != null)
        {
            String error = "";
            boolean isValid = true;

            String name = nameFld.getText();
            if(name.isEmpty()) {
                error += "Error: Name is required!\n";
                isValid = false;
            }

            Integer age = null;
            if(ageFld.getText().isEmpty()){
                error += "Error: Age is required!\n";
                isValid = false;
            }
            else try {
                age = Integer.parseInt(ageFld.getText());
            }catch(NumberFormatException ex){
                error += "Error: Invalid age value!\n";
                isValid = false;
            }

            String address = addressFld.getText();
            if(address.isEmpty()){
                error += "Error: Address is required!";
            }

            if(isValid) {
                personStore.updatePerson(selectedPerson, name, age, address);
                errorMsg.setText("");
            }
            else
                errorMsg.setText(error);

        }

    }

}

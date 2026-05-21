package bd.edu.seu.bank.controller;

import bd.edu.seu.bank.HelloApplication;
import bd.edu.seu.bank.services.UserService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class RegistrationController {

    @FXML
    public TextField mobileTextField;

    @FXML
    public TextField nameTextField;

    @FXML
    public PasswordField pinField;


    @FXML
    public void loginHereEvent(MouseEvent event) {
        HelloApplication.switchScene("login");

    }


    @FXML
    public void registerButton(ActionEvent event) {

        String mobile = mobileTextField.getText().trim();
        String name = nameTextField.getText().trim();
        String pin = pinField.getText();

        if(name.isEmpty() || mobile.isEmpty()||pin.isEmpty())
        {
            Alert alert = new Alert(Alert.AlertType.ERROR,"fill up all field");
            alert.showAndWait();
            return;
        }

        UserService usr = new UserService();
        usr.registration(name, mobile,pin);

        mobileTextField.clear();
        nameTextField.clear();
        pinField.clear();


        HelloApplication.switchScene("login");


    }
}

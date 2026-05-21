package bd.edu.seu.bank.controller;

import bd.edu.seu.bank.HelloApplication;
import bd.edu.seu.bank.models.User;
import bd.edu.seu.bank.services.UserService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {


    @FXML
    public TextField loginMobileTextField;

    @FXML
    public  PasswordField pinField;

    @FXML
    public void loginButton(ActionEvent event) {
        String mobile = loginMobileTextField.getText();
        String pin = pinField.getText();

        if(mobile.isEmpty()|| pin.isEmpty())
        {
            Alert alert = new Alert(Alert.AlertType.ERROR,"fill all file");
            alert.showAndWait();
        }

        UserService usr = new UserService();
         User ur = usr.login(mobile, pin);
         if(ur==null)
         {
             Alert alert = new Alert(Alert.AlertType.ERROR,"invalid");
             alert.showAndWait();
             return ;
         }
         HelloApplication.currentUser = ur;
        loginMobileTextField.clear();
        pinField.clear();
        HelloApplication.switchScene("dashboard");

    }
}

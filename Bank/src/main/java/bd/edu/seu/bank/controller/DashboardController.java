package bd.edu.seu.bank.controller;

import bd.edu.seu.bank.HelloApplication;
import bd.edu.seu.bank.models.Transaction;
import bd.edu.seu.bank.services.TransactionService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML
    public Label balanceLabel;

    @FXML
    public TextField depositMobileField;
    @FXML
    public TextField withdrawMobileField;

    @FXML
    public Label dashboardNameLabel;

    @FXML
    public TextField depositAmountField;

    @FXML
    public TextField withdeawAmountField;

    @FXML
    public void depositButton(ActionEvent event) {
        String mobile = depositMobileField.getText();
        String amount = depositAmountField.getText();

        double taka = Double.parseDouble(amount);


        TransactionService transactionService = new TransactionService();
        transactionService.addTransaction(mobile,"Deposit", taka);
        updateBalance();

    }

    @FXML
    public void logoutButton(ActionEvent event) {
        HelloApplication.currentUser = null;
        HelloApplication.switchScene("login");

    }

    @FXML
    public void statementButton(ActionEvent event) {
        HelloApplication.switchScene("satement");

    }

    @FXML
    public void withdrawButton(ActionEvent event) {
        String mobile = withdrawMobileField.getText();
        String amount = withdeawAmountField.getText();

        double taka = Double.parseDouble(amount);


        TransactionService transactionService = new TransactionService();
        transactionService.addTransaction(mobile,"Withdraw", taka);
        updateBalance();


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        dashboardNameLabel.setText(HelloApplication.currentUser.getName());
        updateBalance();


    }
    public void updateBalance()
    {
        TransactionService transactionService = new TransactionService();
        double balance = transactionService.getBalance(HelloApplication.currentUser.getMobile());
        balanceLabel.setText(balance+"");

    }

}

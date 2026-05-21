package bd.edu.seu.bank.controller;

import bd.edu.seu.bank.HelloApplication;
import bd.edu.seu.bank.models.Transaction;
import bd.edu.seu.bank.services.TransactionService;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class StatementController implements Initializable {


    @FXML
    public TableView<Transaction> tableView;


    @FXML
    public TableColumn<Transaction, Number> amountColumn;

    @FXML
    public Label balanceLabel;



    @FXML
    public TableColumn<Transaction, String> mobileColumn;

    @FXML
    public TextField searchField;

    @FXML
    public Label statementNameLabel;

    @FXML
    public TableColumn<Transaction, String> typeColumn;

    public static ObservableList<Transaction> transactionObservableList = FXCollections.observableArrayList();

    @FXML
    public Button updateButton;

    @FXML
    public Button saveButton;

    @FXML
    public Button deleteButton;

    @FXML
    public TextField mobileStateField;

    @FXML
    public TextField typeStateField;

    @FXML
    public  TextField amountStateField ;

    @FXML
    public void dashboardButton(ActionEvent event) {
        HelloApplication.switchScene("dashboard");

    }

    @FXML
    public void logoutButton(ActionEvent event) {
        HelloApplication.currentUser = null;
        HelloApplication.switchScene("login");


    }

    @FXML
   public void searchEvent(KeyEvent event) {
        String text = searchField.getText();
        List<Transaction> filterList = new ArrayList<>();
        TransactionService transactionService = new TransactionService();
        List<Transaction> allTransaction  = transactionService.getAllTransaction(HelloApplication.currentUser.getMobile());
        for(Transaction transaction : allTransaction)
        {
            if(transaction.getMobile().startsWith(text) || transaction.getType().toLowerCase().startsWith(text.toLowerCase()))
            {
                filterList.add(transaction);
            }
        }

        transactionObservableList.clear();
        transactionObservableList.addAll(filterList);



    }

    @FXML
   public  void selectEvent(MouseEvent event) {

        Transaction selected = tableView.getSelectionModel().getSelectedItem();
        if(selected==null)
        {
            return;
        }

        mobileStateField.setText(selected.getMobile());
        typeStateField.setText(selected.getType());
        amountStateField.setText(selected.getAmount()+" ");



    }

    @FXML
   public void deleteButton(ActionEvent event) {
        Transaction selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            System.out.println("No transaction selected");
            return;
        }

        TransactionService transactionService = new TransactionService();
        transactionService.delete(selected.getType());

        transactionObservableList.remove(selected);
        updateBalance();

        deleteButton.setVisible(false);
        updateButton.setVisible(true);
        saveButton.setVisible(true);


    }

    @FXML
    void saveActionButton(ActionEvent event) {

    }

    @FXML
    void upActionButton(ActionEvent event) {

        Transaction selected = tableView.getSelectionModel().getSelectedItem();

        String type = typeStateField.getText();
        double amount = Double.parseDouble(amountStateField.getText());

        TransactionService transactionService = new TransactionService();
        transactionService.update(HelloApplication.currentUser.getMobile(), type,amount);


        selected.setType(type);
        selected.setAmount(amount);

        tableView.refresh();

        updateBalance();

        mobileStateField.clear();
        typeStateField.clear();
        amountStateField.clear();




    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        mobileColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getMobile()));
        typeColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getType()));
        amountColumn.setCellValueFactory(c-> new SimpleDoubleProperty(c.getValue().getAmount()));

        statementNameLabel.setText(HelloApplication.currentUser.getName());
        updateBalance();

        TransactionService transactionService = new TransactionService();
        List<Transaction> allTransaction = transactionService.getAllTransaction(HelloApplication.currentUser.getMobile());
        transactionObservableList.addAll(allTransaction);

        tableView.setItems(transactionObservableList);

        deleteButton.setVisible(true);
        updateButton.setVisible(false);
        saveButton.setVisible(false);
    }
    public void updateBalance()
    {
        TransactionService transactionService = new TransactionService();
        double balance = transactionService.getBalance(HelloApplication.currentUser.getMobile());
        balanceLabel.setText(balance+"");

    }
}

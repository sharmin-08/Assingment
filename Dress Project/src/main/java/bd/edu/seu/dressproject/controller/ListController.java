package bd.edu.seu.dressproject.controller;

import bd.edu.seu.dressproject.HelloApplication;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

public class ListController implements Initializable {

    @FXML
    public TableColumn<Dress, Boolean> boostedColumn;

    @FXML
    public TableColumn<Dress, String> colorColumn;

    @FXML
    public TableView<Dress> dressTable;

    @FXML
    public TableColumn<Dress, String> lastPurchaseColumn;

    @FXML
    public TableColumn<Dress, String> nameColumn;

    @FXML
    public TableColumn<Dress, Number> priceColumn;

    @FXML
    public TableColumn<Dress, Number> quantityColumn;

    @FXML
    public TableColumn<Dress, String> typeColumn;

    @FXML
    public Label boostingLabel;

    @FXML
    public Label codeLabel;

    @FXML
    public Label colorLabel;

    @FXML
    public Label dateLabel;

    @FXML
    public Label detailsLabel;

    @FXML
    public Label genderLabel;

    @FXML
    public Label nameLabel;

    @FXML
    public Label priceLabel;

    @FXML
    public Label quantityLabel;

    @FXML
    public Label sizeLabel;

    @FXML
    public Label typeLabel;


    @FXML
    public TextField searchField;

    ObservableList<Dress> dressDetailList;


    @FXML
    public void backButton(ActionEvent event) {
        HelloApplication.sceneSwitch("dress");

    }

    @FXML
    public void showButton(ActionEvent event) {
        Dress selected = dressTable.getSelectionModel().getSelectedItem();

        if(selected != null) {

            codeLabel.setText("Discount Code: " + selected.getDisCode());
        } else {
            codeLabel.setText("Discount Code: ");
        }
    }


    @FXML
   public void searchEvent(KeyEvent event) {
        String searchValue = searchField.getText();

        ObservableList<Dress> filteredList = dressDetailList.filtered(
                d -> d.getName().toLowerCase().contains(searchValue)
                        || d.getType().toLowerCase().contains(searchValue)
                        || d.getColor().toLowerCase().contains(searchValue)
                        || String.valueOf(d.getPrice()).contains(searchValue)
                        || String.valueOf(d.getQuantity()).contains(searchValue)
        );

        dressTable.setItems(filteredList);


    }
    void loadFromDatabase() {
        dressDetailList.clear();

        try {
            Connection connection = ConnectionSingleTone.getConnection();

            PreparedStatement ps = connection.prepareStatement(
                    "SELECT * FROM dress"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                // TableView jonno 7 column only
                Dress d = new Dress(
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("color"),
                        rs.getDouble("prize"),
                        rs.getString("date"),
                        rs.getInt("quantity"),
                        rs.getBoolean("boosted")
                );

                dressDetailList.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void showDressDetails(Dress d) {
        nameLabel.setText("Dress Name: " + d.getName());
        typeLabel.setText("Dress Type: " + d.getType());
        sizeLabel.setText("Available Size: "+d.getSize());
        colorLabel.setText(" Dress Color: " + d.getColor());
        priceLabel.setText("Price: " + d.getPrice());
        detailsLabel.setText("Dress Details: "+d.getDetails());
        dateLabel.setText("Last Purchase: " + d.getLastPurchase());
        quantityLabel.setText(" Available Quantity: " + d.getQuantity());
        genderLabel.setText("Target Customer: "+d.getGender());
        boostingLabel.setText("Boosted: " + (d.isBoosted() ? "Yes" : "No"));
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nameColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getName()));
        typeColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getType()));
        colorColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getColor()));
        priceColumn.setCellValueFactory(c-> new SimpleDoubleProperty(c.getValue().getPrice()));
        lastPurchaseColumn.setCellValueFactory(c-> new SimpleStringProperty(c.getValue().getLastPurchase()));
        quantityColumn.setCellValueFactory(c-> new SimpleIntegerProperty(c.getValue().getQuantity()));

        dressDetailList = FXCollections.observableArrayList();

        dressTable.setItems(dressDetailList);

        loadFromDatabase();

        dressTable.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, oldSelection, newSelection) -> {
                    if (newSelection != null) {
                        showDressDetails(newSelection);
                    } else {
                        clearDressDetails();
                    }
                });

    }
    private void clearDressDetails() {
        nameLabel.setText("Dress Name: ");
        typeLabel.setText(" Dress Type: ");
        sizeLabel.setText("Available Size: ");
        colorLabel.setText(" Dress Color: ");
        priceLabel.setText("Price: ");
        detailsLabel.setText("Dress Details: ");
        dateLabel.setText("Last Purchase: ");
        quantityLabel.setText(" Available Quantity: ");
        genderLabel.setText("Target Customer: ");
        boostingLabel.setText("Facebook Boosting: ");
    }

}

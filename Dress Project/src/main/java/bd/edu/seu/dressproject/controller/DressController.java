package bd.edu.seu.dressproject.controller;

import bd.edu.seu.dressproject.HelloApplication;
import bd.edu.seu.dressproject.util.DressImplement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class DressController implements Initializable {

    @FXML
    public CheckBox boostingCheckBox;

    @FXML
    public DatePicker datePicker;

    @FXML
    public PasswordField discountPasswordField;

    @FXML
    public ChoiceBox<String> dressChoiceBox;

    @FXML
    public ColorPicker dressColorPicker;

    @FXML
    public TextField dressNameTextField;

    @FXML
    public TextArea dressTextArea;

    @FXML
    public ToggleGroup genderToggle;

    @FXML
    public Slider priceSlider;

    @FXML
    public Spinner<Integer> quantitySpinner;

    @FXML
    public ChoiceBox<String> sizeComboBox;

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
    public Label saveLabel;


    @FXML
    public Label sizeLabel;

    @FXML
    public Label typeLabel;

    @FXML
    public void saveButton(ActionEvent event) {

        nameLabel.setText("");
        typeLabel.setText("");
        sizeLabel.setText("");
        genderLabel.setText("");
        detailsLabel.setText("");
        codeLabel.setText("");
        colorLabel.setText("");
        dateLabel.setText("");
        quantityLabel.setText("");
        priceLabel.setText("");

        String name = dressNameTextField.getText().trim();
        if (name.isEmpty()) {
            nameLabel.setText("Dress name is required.");
            return;
        }
        String dressType = dressChoiceBox.getValue();

        if (dressChoiceBox.getValue() == null) {
            typeLabel.setText("Dress type is required.");
            return;
        }
        String size = sizeComboBox.getValue();
        if (sizeComboBox.getValue() == null) {
            sizeLabel.setText("Available size is required.");
            return;
        }

        if (genderToggle.getSelectedToggle() == null) {
            genderLabel.setText("Targeted customer is required.");
            return;
        }

        RadioButton selectGender = (RadioButton) genderToggle.getSelectedToggle();
        String gender = selectGender.getText();

        String dressDetails = dressTextArea.getText();
        if (dressDetails.length() > 50) {
            detailsLabel.setText("Only 50 characters is allowed.");
            return;
        }
        String discountCode = discountPasswordField.getText();
        if (discountCode.equals("SECRET20")) {
            codeLabel.setText("Same code already exists.");
            return;
        }
        boolean boosting = boostingCheckBox.isSelected();
        Color color = dressColorPicker.getValue();
        if (dressColorPicker.getValue() == null) {
            colorLabel.setText("Dress color is required.");
            return;
        }
        LocalDate date = datePicker.getValue();
        String formattedDate = date.toString();
        if ( date.isAfter(LocalDate.now())) {
            dateLabel.setText("Date can't be future date.");
            return;
        }
        Integer quantity = quantitySpinner.getValue();
        if (quantity == null || quantity < 0) {
            quantityLabel.setText("Quantity can't be less than zero.");
            return;
        }
        double price = priceSlider.getValue();
        if ( price < 500) {
            priceLabel.setText("Price must be at least 500.");
            return;
        }

     Dress dress = new Dress(name, dressType, color.toString(), price, formattedDate,
                            quantity, boosting, discountCode, dressDetails, gender, size);

        DressImplement di = new DressImplement();
        di.save(dress);

       Dress d = new Dress();
       d.setGender(gender);
       Dress d1= new Dress();
       d1.setDisCode(discountCode);
        saveLabel.setText("Dress information saved in TXT File");



    }
//    void write(String line)
//    {
//        try{
//            RandomAccessFile file = new RandomAccessFile("save.txt","rw");
//            file.seek(file.length());
//            file.writeBytes(line+"\n");
//        } catch(FileNotFoundException e)
//
//        {
//            IO.println("File not found");
//        }catch(IOException e){
//            IO.println("Faild to open");
//            e.printStackTrace();
//        }
//    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> dressList = FXCollections.observableArrayList();
        dressList.add("Sweater");
        dressList.add("Hoodie");
        dressChoiceBox.setItems(dressList);

        ObservableList<String> sizeList = FXCollections.observableArrayList();
        sizeList.add("Large");
        sizeList.add("Medium");
        sizeList.add("Small");
        sizeComboBox.setItems(sizeList);

        SpinnerValueFactory<Integer> valueFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 500, 0);


        quantitySpinner.setValueFactory(valueFactory);


        priceSlider.setMin(500);
        priceSlider.setMax(10000);
        priceSlider.setValue(500);


    }


    @FXML
     public void showButton(ActionEvent event) {
        HelloApplication.sceneSwitch("list");

    }

}

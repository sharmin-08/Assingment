module bd.edu.seu.bank {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;



    opens bd.edu.seu.bank to javafx.fxml;
    exports bd.edu.seu.bank;

    opens bd.edu.seu.bank.controller to javafx.fxml;
    exports bd.edu.seu.bank.controller;
}
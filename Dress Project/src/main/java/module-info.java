module bd.edu.seu.dressproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens bd.edu.seu.dressproject to javafx.fxml;
    exports bd.edu.seu.dressproject;

    opens bd.edu.seu.dressproject.controller to javafx.fxml;
    exports bd.edu.seu.dressproject.controller;
}
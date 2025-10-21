module dk.easv.advancedcalculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens dk.easv.advancedcalculator to javafx.fxml;
    exports dk.easv.advancedcalculator;
    exports dk.easv.advancedcalculator.controller;
    opens dk.easv.advancedcalculator.controller to javafx.fxml;
}
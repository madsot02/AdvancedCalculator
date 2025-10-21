package dk.easv.advancedcalculator.controller;

import dk.easv.advancedcalculator.bll.CalculatorLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

//Procent, PlusMinus, Comma

public class CalculatorController {

    private boolean operationState = false;
    private int input1;
    private int input2;
    private String Operator;
    private final CalculatorLogic logic = new CalculatorLogic();

    @FXML
    private TextField txtResult;

    @FXML
    private void onBtnResetClick(ActionEvent actionEvent) {
        txtResult.clear();
        input1 = 0;
        input2 = 0;
        Operator = null;
        operationState = false;
    }

    @FXML
    private void onBtnPlusMinusClick(ActionEvent actionEvent) {
        operationState = true;
    }

    @FXML
    private void onBtnMultiplyClick(ActionEvent actionEvent) {
        Operator = "x";
        input1 = Integer.parseInt(txtResult.getText());
        operationState = true;
        txtResult.clear();
    }

    @FXML
    private void onBtnPlusClick(ActionEvent actionEvent) {
        Operator = "+";
        input1 = Integer.parseInt(txtResult.getText());
        operationState = true;
        txtResult.clear();
    }

    @FXML
    private void onBtnMinusClick(ActionEvent actionEvent) {
        Operator = "-";
        input1 = Integer.parseInt(txtResult.getText());
        operationState = true;
        txtResult.clear();
    }

    @FXML
    private void onBtnPercentClick(ActionEvent actionEvent) {
        Operator = "%";
        input1 = Integer.parseInt(txtResult.getText());
        operationState = true;
        txtResult.clear();
    }

    @FXML
    private void onBtnDivideClick(ActionEvent actionEvent) {
        Operator = "/";
        input1 = Integer.parseInt(txtResult.getText());
        operationState = true;
        txtResult.clear();
    }

    @FXML
    private void onBtnNumberSevenClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "7");
    }

    @FXML
    private void onBtnNumberEightClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "8");
    }

    @FXML
    private void onBtnNumberNineClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "9");
    }

    @FXML
    private void onBtnNumberFourClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "4");
    }

    @FXML
    private void onBtnNumberFiveClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "5");
    }

    @FXML
    private void onBtnNumberSixClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "6");
    }

    @FXML
    private void onBtnNumberOneClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "1");
    }

    @FXML
    private void onBtnNumberTwoClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "2");
    }

    @FXML
    private void onBtnNumberThreeClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "3");
    }

    @FXML
    private void onBtnNumberZeroClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + "0");
    }

    @FXML
    private void onBtnCommaClick(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText() + ".");
    }

    @FXML
    private void onBtnEqualsClick(ActionEvent actionEvent) {
        if (!txtResult.getText().isEmpty() && Operator != null) {
            input2 = Integer.parseInt(txtResult.getText());
            String result = logic.calculate(input1, input2, Operator);


            txtResult.setText(String.valueOf(result));
            operationState = false;
            Operator = null;
        }
    }
}

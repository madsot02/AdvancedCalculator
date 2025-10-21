package dk.easv.advancedcalculator.bll;

public class CalculatorLogic {
    public String calculate(int input1, int input2, String operator) {
            int result;

            if (operator.equals("+")) {
                result = input1 + input2;
            } else if (operator.equals("-")) {
                result = input1 - input2;
            } else if (operator.equals("x")) {
                result = input1 * input2;
            } else if (operator.equals("/")) {
                if (input2 == 0) {
                    return "Error";
                }
                result = input1 / input2;
            } else {
                return "Invalid Operator";
            }

            return String.valueOf(result);
        }
}
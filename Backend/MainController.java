package Backend;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

public class MainController {

    @FXML
    private TextField display;

    private String currentInput = "";
    private String operator = "";
    private double firstNumber = 0;

    // This runs automatically when the FXML loads
    @FXML
    private void initialize() {
        // Listen for key presses on the display
        display.setOnKeyPressed(this::handleKeyPress);

        // Make display focusable
        display.setFocusTraversable(true);

        // Auto-focus when app starts
        javafx.application.Platform.runLater(() -> display.requestFocus());
    }

    // Handles keyboard input
    @FXML
    private void handleKeyPress(KeyEvent event) {
        String key = event.getText();

        switch (event.getCode()) {
            case ENTER:     processInput("="); break;
            case BACK_SPACE:
                // Delete last character
                if (!currentInput.isEmpty()) {
                    currentInput = currentInput.substring(0, currentInput.length() - 1);
                    display.setText(currentInput);
                }
                break;
            case ESCAPE:    processInput("C"); break;
            default:
                if (key.matches("[0-9]"))       processInput(key);
                else if (key.equals("."))        processInput(".");
                else if (key.matches("[+\\-*/]"))processInput(key);
                else if (key.equals("="))        processInput("=");
                break;
        }
    }

    // Handles button clicks
    @FXML
    private void handleButton(javafx.event.ActionEvent event) {
        String value = ((Button) event.getSource()).getText();
        processInput(value);
    }

    // Main logic — shared by both keyboard and buttons
    private void processInput(String value) {

        if (value.matches("[0-9]")) {
            currentInput += value;
            display.setText(currentInput);

        } else if (value.equals(".")) {
            if (!currentInput.contains(".")) {
                currentInput += ".";
                display.setText(currentInput);
            }

        } else if (value.equals("C")) {
            currentInput = "";
            operator = "";
            firstNumber = 0;
            display.setText("");

        } else if (value.matches("[+\\-*/]")) {
            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
                operator = value;
                currentInput = "";
            }

        } else if (value.equals("=")) {
            if (!currentInput.isEmpty() && !operator.isEmpty()) {
                double secondNumber = Double.parseDouble(currentInput);
                double result = 0;

                switch (operator) {
                    case "+": result = firstNumber + secondNumber; break;
                    case "-": result = firstNumber - secondNumber; break;
                    case "*": result = firstNumber * secondNumber; break;
                    case "/":
                        if (secondNumber == 0) {
                            display.setText("Error: ÷ by 0");
                            currentInput = "";
                            operator = "";
                            return;
                        }
                        result = firstNumber / secondNumber;
                        break;
                }

                if (result == (long) result) {
                    display.setText(String.valueOf((long) result));
                    currentInput = String.valueOf((long) result);
                } else {
                    display.setText(String.valueOf(result));
                    currentInput = String.valueOf(result);
                }
                operator = "";
            }
        }
    }
}
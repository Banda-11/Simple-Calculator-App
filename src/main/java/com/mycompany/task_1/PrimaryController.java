package com.mycompany.task_1;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.KeyCode;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import java.net.URL;
import java.util.ResourceBundle;

public class PrimaryController implements Initializable {

    @FXML private Label lblDisplay, lblHistory;
    @FXML private AnchorPane rootPane;
    
    private boolean start = true;
    private boolean isDark = true;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadStyle("dark");
        Platform.runLater(() -> {
            rootPane.getScene().addEventFilter(KeyEvent.KEY_PRESSED, this::handleKeyboard);
            rootPane.requestFocus();
        });
    }

    private void handleKeyboard(KeyEvent event) {
        KeyCode code = event.getCode();
        String text = event.getText();

        if (event.isShiftDown() && code == KeyCode.DIGIT9) appendToDisplay("(");
        else if (event.isShiftDown() && code == KeyCode.DIGIT0) appendToDisplay(")");
        else if (event.isShiftDown() && code == KeyCode.DIGIT5) onPercentClicked(); 
        
        else if (code == KeyCode.ENTER) { onEqualClicked(); event.consume(); }
        else if (code == KeyCode.BACK_SPACE) { onErase(); event.consume(); }
        else if (code == KeyCode.ESCAPE) onClearClicked();
        
        else if (text.matches("[0-9]")) appendToDisplay(text);
        else if (text.matches("[\\+\\-\\*/]")) {
            String op = text.equals("*") ? "×" : text;
            appendToDisplay(" " + op + " ");
        }
        else if (text.equals(".")) onPointClicked();
    }

    private void appendToDisplay(String value) {
        String current = lblDisplay.getText();
        
        if (start || current.equals("Error")) {
            if (value.matches(" [\\+\\-×/] ")) {
                lblDisplay.setText(current + value);
            } else {
                lblDisplay.setText(value.trim());
            }
            start = false;
        } else {
            lblDisplay.setText(current + value);
        }
    }

    @FXML
    private void onEqualClicked() {
        String expressionText = lblDisplay.getText().trim();
        if (expressionText.isEmpty() || expressionText.equals("Error")) return;

        try {
            String mathExpression = expressionText.replace("×", "*").replace("%", "/100").replaceAll("\\s+", "");
            
            Expression e = new ExpressionBuilder(mathExpression).build();
            double res = e.evaluate();
            
            lblHistory.setText(expressionText + " =");
            lblDisplay.setText(format(res));
            start = true; 
        } catch (Exception ex) {
            lblDisplay.setText("Error");
            start = true;
        }
    }

    @FXML private void onNumberClicked(ActionEvent e) { appendToDisplay(((Button)e.getSource()).getText()); }
    
    @FXML private void onOperatorClicked(ActionEvent e) { 
        String op = ((Button)e.getSource()).getText();
        appendToDisplay(" " + op + " "); 
    }

    @FXML private void onClearClicked() { 
        lblDisplay.setText("0"); 
        lblHistory.setText(""); 
        start = true; 
    }

    private void onErase() {
        String t = lblDisplay.getText();
        if (t.length() > 1) lblDisplay.setText(t.substring(0, t.length()-1));
        else { lblDisplay.setText("0"); start = true; }
    }

    @FXML private void onPointClicked() {
        if (lblDisplay.getText().equals("Error")) lblDisplay.setText("0");
        if (!lblDisplay.getText().contains(".")) lblDisplay.setText(lblDisplay.getText() + ".");
    }

    @FXML private void onModeToggle() {
        rootPane.getStylesheets().clear();
        isDark = !isDark;
        loadStyle(isDark ? "dark" : "light");
        rootPane.requestFocus();
    }

    private String format(double d) {
        return (d == (long) d) ? String.format("%d", (long) d) : String.valueOf(d);
    }

    private void loadStyle(String t) {
        URL res = getClass().getResource("/Styles/" + t + ".css");
        if (res != null) rootPane.getStylesheets().add(res.toExternalForm());
    }

    @FXML private void onPercentClicked() { appendToDisplay("%"); }
    
    @FXML private void onBracketClicked(ActionEvent e) { appendToDisplay(((Button)e.getSource()).getText()); }
    
    @FXML private void onReverseClicked() { 
        try {
            double val = Double.parseDouble(lblDisplay.getText());
            lblDisplay.setText(format(val * -1));
        } catch (Exception e) {}
    }
}
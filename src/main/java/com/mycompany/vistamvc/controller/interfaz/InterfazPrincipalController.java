/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.vistamvc.controller.interfaz;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author HP
 */
public class InterfazPrincipalController implements Initializable {

    /**
     * Initializes the controller class.
     *
     */
    private static final String ERROR_CLASS = "error-state";
    private static final String SUCCESS_CLASS = "success-state";

    private static final DecimalFormat RESULT_FORMAT;

    static {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        RESULT_FORMAT = new DecimalFormat("#,##0.######", symbols);
        RESULT_FORMAT.setRoundingMode(RoundingMode.HALF_UP);
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }
    @FXML
    private VBox rootContainer;

    @FXML
    private Label titleLabel;

    @FXML
    private Label subtitleLabel;

    @FXML
    private VBox cardContainer;

    @FXML
    private TextField firstNumberField;

    @FXML
    private TextField secondNumberField;

    @FXML
    private HBox actionsBar;

    @FXML
    private Button sumButton;

    @FXML
    private Button clearButton;

    @FXML
    private VBox resultPanel;

    @FXML
    private Label statusBadgeLabel;

    @FXML
    private Label resultValueLabel;

    @FXML
    private Label feedbackLabel;

    @FXML
    private void initialize() {
        clearErrorOnType(firstNumberField);
        clearErrorOnType(secondNumberField);
        resetResultPanel();
    }

    @FXML
    private void handleSumar() {
        clearValidationVisuals();

        String rawFirst = normalizeDecimalInput(firstNumberField.getText());
        String rawSecond = normalizeDecimalInput(secondNumberField.getText());

        BigDecimal firstValue = parseDecimal(rawFirst);
        BigDecimal secondValue = parseDecimal(rawSecond);

        boolean firstInvalid = firstValue == null;
        boolean secondInvalid = secondValue == null;

        if (firstInvalid || secondInvalid) {
            if (firstInvalid) {
                addStyleClass(firstNumberField, ERROR_CLASS);
            }
            if (secondInvalid) {
                addStyleClass(secondNumberField, ERROR_CLASS);
            }
            showValidationError(buildErrorMessage(firstInvalid, secondInvalid));
            return;
        }

        BigDecimal total = firstValue.add(secondValue);
        showSuccess(total);
    }

    @FXML
    private void handleLimpiar() {
        firstNumberField.clear();
        secondNumberField.clear();
        clearValidationVisuals();
        resetResultPanel();
        firstNumberField.requestFocus();
    }

    private void clearErrorOnType(TextField field) {
        field.textProperty().addListener((obs, oldVal, newVal) -> {
            if (field.getStyleClass().contains(ERROR_CLASS)) {
                removeStyleClass(field, ERROR_CLASS);
                if (!firstNumberField.getStyleClass().contains(ERROR_CLASS)
                        && !secondNumberField.getStyleClass().contains(ERROR_CLASS)) {
                    hideFeedback();
                }
            }
        });
    }

    private String normalizeDecimalInput(String text) {
        if (text == null) {
            return "";
        }
        return text.trim().replace(',', '.');
    }

    private BigDecimal parseDecimal(String normalized) {
        if (normalized.isEmpty()) {
            return null;
        }
        try {
            BigDecimal value = new BigDecimal(normalized);
            return value;
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private String buildErrorMessage(boolean firstInvalid, boolean secondInvalid) {
        if (firstInvalid && secondInvalid) {
            return "Ambos campos deben contener números válidos (por ejemplo: 12 o 3.5).";
        }
        if (firstInvalid) {
            return "El primer número no es válido. Ingresa solo caracteres numéricos.";
        }
        return "El segundo número no es válido. Ingresa solo caracteres numéricos.";
    }

    private void showSuccess(BigDecimal total) {
        addStyleClass(statusBadgeLabel, SUCCESS_CLASS);
        statusBadgeLabel.setText("Calculado");
        resultValueLabel.setText(RESULT_FORMAT.format(total));
        hideFeedback();
    }

    private void showValidationError(String message) {
        addStyleClass(resultPanel, ERROR_CLASS);
        addStyleClass(resultValueLabel, ERROR_CLASS);
        addStyleClass(statusBadgeLabel, ERROR_CLASS);

        statusBadgeLabel.setText("Error");
        resultValueLabel.setText("Entrada inválida");

        feedbackLabel.setText(message);
        feedbackLabel.setVisible(true);
        feedbackLabel.setManaged(true);
    }

    private void resetResultPanel() {
        statusBadgeLabel.setText("Listo");
        resultValueLabel.setText("—");
        hideFeedback();
    }

    private void clearValidationVisuals() {
        removeStyleClass(firstNumberField, ERROR_CLASS);
        removeStyleClass(secondNumberField, ERROR_CLASS);
        removeStyleClass(resultPanel, ERROR_CLASS);
        removeStyleClass(resultValueLabel, ERROR_CLASS);
        removeStyleClass(statusBadgeLabel, ERROR_CLASS);
        removeStyleClass(statusBadgeLabel, SUCCESS_CLASS);
    }

    private void hideFeedback() {
        feedbackLabel.setText("");
        feedbackLabel.setVisible(false);
        feedbackLabel.setManaged(false);
    }

    private void addStyleClass(Node node, String styleClass) {
        if (!node.getStyleClass().contains(styleClass)) {
            node.getStyleClass().add(styleClass);
        }
    }

    private void removeStyleClass(Node node, String styleClass) {
        node.getStyleClass().removeAll(styleClass);
    }
}


package com.xmljson.controller;

import com.xmljson.service.ConversionService;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {


    @FXML
    private ComboBox<String> conversionType;

    @FXML
    private TextArea inputArea;

    @FXML
    private TextArea outputArea;

    @FXML
    private Button convertButton;

    @FXML
    private Button clearButton;

    @FXML
    private Button copyButton;

    @FXML
    private Button generateXsdButton;
    @FXML
    private TextField rootNameField;

    private final ConversionService conversionService =
            new ConversionService();

    @FXML
    public void initialize() {

        conversionType.getItems().addAll(
                "XML → JSON",
                "JSON → XML",
                "XML → YAML",
                "YAML → XML",
                "JSON → YAML",
                "YAML → JSON"
        );

        conversionType.setValue("XML → JSON");

        convertButton.setOnAction(event -> convert());
        clearButton.setOnAction(event -> clear());
        copyButton.setOnAction(event -> copy());

        generateXsdButton.setOnAction(event -> generateXsd());
        rootNameField.setText("student");
    }



    private void convert() {

        String input = inputArea.getText();
        String type = conversionType.getValue();

        // Vérifier si le contenu est vide
        if (input == null || input.isBlank()) {
            outputArea.setText(
                    "Error: Please enter some data before converting."
            );
            return;
        }

        // Vérifier si le type est sélectionné
        if (type == null) {
            outputArea.setText(
                    "Error: Please select a conversion type."
            );
            return;
        }

        try {

            // Effectuer la conversion
            String result = conversionService.convert(input, type);

            // Afficher le résultat
            outputArea.setText(result);

        } catch (Exception e) {

            // Afficher un message d'erreur
            outputArea.setText(
                    "Conversion failed!\n\n" + e.getMessage()
            );
        }
    }


    private void clear() {

        inputArea.clear();
        outputArea.clear();
    }

    private void copy() {

        String result = outputArea.getText();

        if (result == null || result.isBlank()) {
            return;
        }

        javafx.scene.input.ClipboardContent content =
                new javafx.scene.input.ClipboardContent();

        content.putString(result);

        javafx.scene.input.Clipboard.getSystemClipboard()
                .setContent(content);
    }


    private void generateXsd() {

        try {
            String rootName = rootNameField.getText().trim();

            if (rootName.isEmpty()) {
                outputArea.setText("Please enter a root element name.");
                return;
            }

            java.util.List<com.xmljson.xsd.XsdElement> elements =
                    java.util.List.of(
                            new com.xmljson.xsd.XsdElement("name", "string", true),
                            new com.xmljson.xsd.XsdElement("age", "integer", true),
                            new com.xmljson.xsd.XsdElement("email", "string", false)
                    );

            com.xmljson.xsd.XsdGenerator generator =
                    new com.xmljson.xsd.XsdGenerator();

            String result = generator.generate(rootName, elements);

            outputArea.setText(result);

        } catch (Exception e) {
            outputArea.setText("XSD Generation Error:\n" + e.getMessage());
        }
    }


}

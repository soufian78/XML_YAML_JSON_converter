
package com.xmljson.service;

import com.xmljson.converter.*;

public class ConversionService {

    // XML et JSON
    private final XmlToJsonConverter xmlToJson =
            new XmlToJsonConverter();

    private final JsonToXmlConverter jsonToXml =
            new JsonToXmlConverter();

    // XML et YAML
    private final XmlToYamlConverter xmlToYaml =
            new XmlToYamlConverter();

    private final YamlToXmlConverter yamlToXml =
            new YamlToXmlConverter();

    // JSON et YAML
    private final JsonToYamlConverter jsonToYaml =
            new JsonToYamlConverter();

    private final YamlToJsonConverter yamlToJson =
            new YamlToJsonConverter();


    public String convert(String input, String type) {

        // Vérifier que l'entrée n'est pas vide
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(
                    "Input cannot be empty."
            );
        }

        // Choisir le convertisseur
        return switch (type) {

            case "XML → JSON" ->
                    xmlToJson.convert(input);

            case "JSON → XML" ->
                    jsonToXml.convert(input);

            case "XML → YAML" ->
                    xmlToYaml.convert(input);

            case "YAML → XML" ->
                    yamlToXml.convert(input);

            case "JSON → YAML" ->
                    jsonToYaml.convert(input);

            case "YAML → JSON" ->
                    yamlToJson.convert(input);

            default -> throw new IllegalArgumentException(
                    "Unsupported conversion type."
            );
        };
    }
}

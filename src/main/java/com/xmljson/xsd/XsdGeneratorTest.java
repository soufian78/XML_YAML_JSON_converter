
package com.xmljson.xsd;

import java.util.List;

public class XsdGeneratorTest {

    public static void main(String[] args) {

        // Définir les éléments de notre XML
        List<XsdElement> elements = List.of(
                new XsdElement("name", "string", true),
                new XsdElement("age", "integer", true),
                new XsdElement("email", "string", false)
        );

        // Créer le générateur
        XsdGenerator generator = new XsdGenerator();

        // Générer le schéma XSD
        String result = generator.generate("student", elements);

        // Afficher le résultat
        System.out.println(result);
        XsdFileWriter writer = new XsdFileWriter();
        XsdValidator validator = new XsdValidator();

        boolean valid = validator.validate("student.xsd");

        System.out.println("Is XSD valid? " + valid);

        try {
            writer.save(result, "student.xsd");
            System.out.println("XSD file created successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

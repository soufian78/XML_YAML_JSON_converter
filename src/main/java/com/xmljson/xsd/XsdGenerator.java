
package com.xmljson.xsd;

import java.util.List;

public class XsdGenerator {

    public String generate(String rootName, List<XsdElement> elements) {

        StringBuilder xsd = new StringBuilder();

        // Déclaration XML
        xsd.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");

        // Début du schéma
        xsd.append("<xs:schema xmlns:xs=\"http://www.w3.org/2001/XMLSchema\">\n\n");

        // Élément racine
        xsd.append("    <xs:element name=\"")
                .append(rootName)
                .append("\">\n");

        xsd.append("        <xs:complexType>\n");
        xsd.append("            <xs:sequence>\n");

        // Ajouter les éléments enfants
        for (XsdElement element : elements) {

            xsd.append("                <xs:element name=\"")
                    .append(element.getName())
                    .append("\" type=\"xs:")
                    .append(element.getType())
                    .append("\" minOccurs=\"")
                    .append(element.isRequired() ? "1" : "0")
                    .append("\"/>\n");
        }

        // Fermeture des balises
        xsd.append("            </xs:sequence>\n");
        xsd.append("        </xs:complexType>\n");
        xsd.append("    </xs:element>\n\n");

        xsd.append("</xs:schema>");

        return xsd.toString();
    }
}


package com.xmljson.xsd;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class XsdFileWriter {

    public void save(String xsdContent, String filePath)
            throws IOException {

        Path path = Path.of(filePath);

        // Vérifier l'extension
        if (!filePath.toLowerCase().endsWith(".xsd")) {
            throw new IllegalArgumentException(
                    "The file must have an .xsd extension."
            );
        }

        // Écrire le contenu dans le fichier
        Files.writeString(
                path,
                xsdContent,
                StandardCharsets.UTF_8
        );
    }
}


package com.xmljson.converter;

import org.json.JSONObject;
import org.json.XML;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.constructor.SafeConstructor;

import java.util.Map;

public class YamlToXmlConverter {

    public String convert(String yamlText) {

        // Configurer le chargement sécurisé du YAML
        LoaderOptions options = new LoaderOptions();
        Yaml yaml = new Yaml(new SafeConstructor(options));

        // Charger le contenu YAML
        Object data = yaml.load(yamlText);

        // Vérifier que le YAML contient un objet
        if (!(data instanceof Map<?, ?> map)) {
            throw new IllegalArgumentException(
                    "YAML must contain an object with a root element."
            );
        }

        // Convertir Map en JSONObject
        JSONObject json = new JSONObject(map);

        // Convertir JSONObject en XML
        return XML.toString(json);
    }
}

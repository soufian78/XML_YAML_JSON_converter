
package com.xmljson.converter;

import org.json.JSONObject;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.constructor.SafeConstructor;

import java.util.Map;

public class YamlToJsonConverter {

    public String convert(String yamlText) {

        // Configurer le chargement sécurisé
        LoaderOptions options = new LoaderOptions();
        Yaml yaml = new Yaml(new SafeConstructor(options));

        // Lire le contenu YAML
        Object data = yaml.load(yamlText);

        // Vérifier que la racine est un objet
        if (!(data instanceof Map<?, ?> map)) {
            throw new IllegalArgumentException(
                    "YAML must contain an object."
            );
        }

        // Convertir Map en JSONObject
        JSONObject json = new JSONObject(map);

        // Générer un JSON bien formaté
        return json.toString(4);
    }
}


package com.xmljson.converter;

import org.json.JSONObject;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

public class JsonToYamlConverter {

    public String convert(String jsonText) {

        // Lire le contenu JSON
        JSONObject json = new JSONObject(jsonText);

        // Configurer le format YAML
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        options.setPrettyFlow(true);

        // Créer le convertisseur YAML
        Yaml yaml = new Yaml(options);

        // Convertir JSON en YAML
        return yaml.dump(json.toMap());
    }
}

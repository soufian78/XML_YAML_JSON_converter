
package com.xmljson.converter;

import org.json.JSONObject;
import org.json.XML;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.Yaml;

public class XmlToYamlConverter {

    public String convert(String xml) {

        // Convertir XML en JSONObject
        JSONObject json = XML.toJSONObject(xml);

        // Configurer le format YAML
        DumperOptions options = new DumperOptions();
        options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
        options.setPrettyFlow(true);

        // Convertir JSONObject en YAML
        Yaml yaml = new Yaml(options);

        return yaml.dump(json.toMap());
    }
}

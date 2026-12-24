
package com.xmljson.converter;

import org.json.JSONObject;
import org.json.XML;

public class JsonToXmlConverter {

    public String convert(String jsonString) {

        JSONObject json = new JSONObject(jsonString);

        return XML.toString(json);
    }
}

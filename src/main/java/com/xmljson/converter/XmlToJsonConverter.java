
package com.xmljson.converter;

import org.json.JSONObject;
import org.json.XML;

public class XmlToJsonConverter {

    public String convert(String xml) {

        JSONObject json = XML.toJSONObject(xml);

        return json.toString(4);
    }
}

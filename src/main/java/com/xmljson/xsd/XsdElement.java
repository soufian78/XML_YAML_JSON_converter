
package com.xmljson.xsd;

public class XsdElement {

    private String name;
    private String type;
    private boolean required;

    public XsdElement(String name, String type, boolean required) {
        this.name = name;
        this.type = type;
        this.required = required;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public boolean isRequired() {
        return required;
    }
}

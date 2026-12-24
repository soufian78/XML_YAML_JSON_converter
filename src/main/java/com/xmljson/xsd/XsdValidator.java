
package com.xmljson.xsd;

import javax.xml.XMLConstants;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.File;

public class XsdValidator {


    public boolean validate(String xsdPath) {
        try {
            SchemaFactory factory = SchemaFactory.newInstance(
                    XMLConstants.W3C_XML_SCHEMA_NS_URI
            );

            factory.setFeature(
                    XMLConstants.FEATURE_SECURE_PROCESSING, true
            );

            Schema schema = factory.newSchema(new File(xsdPath));

            System.out.println("XSD loaded successfully!");
            return schema != null;

        } catch (Exception e) {
            System.out.println("XSD VALIDATION ERROR:");
            e.printStackTrace();
            return false;
        }
    }

}

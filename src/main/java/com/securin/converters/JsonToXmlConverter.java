package com.securin.converters;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
public class JsonToXmlConverter implements XMLJSONConverterI{

    @Override
    public void convertJSONtoXML(File json, File xml) {
        try {
            if (!json.exists()){
                throw new IllegalAccessException("Json File Does Not Exists: " + json.getPath());
            }
            String jsonContent = readFile(json);
            String xmlContent = convertJsonToXml(jsonContent);

            ensureOutputDirectory(xml);
            writeFile(xml, xmlContent);
        } catch (Exception e) {
            throw new RuntimeException("Conversion Failed");
        }
    }



//    Read File and return json content
    private String readFile(File file) throws IOException {
        StringBuilder content = new StringBuilder();

        FileReader fileReader = new FileReader(file);
        BufferedReader reader = new BufferedReader(fileReader);

        String line;
        while((line = reader.readLine())!=null){
            content.append(line).append("\n");
        }
        reader.close();
        return content.toString().trim();
    }

//    if there is no output directory then create one
    private void ensureOutputDirectory(File xml) {
        File parentFolder = xml.getParentFile();
        if (parentFolder != null && !parentFolder.exists()) {
            parentFolder.mkdirs();
        }
    }

//    write the json data returned in output file
    private void writeFile(File file, String xmlContent) throws IOException {
        FileWriter fileWriter = new FileWriter(file);
        BufferedWriter writer = new BufferedWriter(fileWriter);
        writer.write(xmlContent);
        writer.close();
    }


//    Convert data to xml
    private String convertJsonToXml(String jsonContent) throws IllegalAccessException {
        if (jsonContent.isEmpty() || jsonContent.trim().isEmpty()){
            throw new IllegalAccessException("JSON Empty");
        }
        StringBuilder xml = new StringBuilder();
        Object json = parseJson(jsonContent);

        if (json instanceof JSONObject) {
            processObject((JSONObject) json, xml, null, true);
        } else {
            processArray((JSONArray) json, xml, null, true);
        }
                
        return xml.toString();
    }

    private Object parseJson(String jsonContent) {
        try {
            return new JSONObject(jsonContent);
        } catch (Exception e) {
            return new JSONArray(jsonContent);
        }
    }

    private void processValue(Object value, StringBuilder xml, String name) {
        if (value instanceof JSONObject) {
            processObject((JSONObject) value, xml, name, false);
        } else if (value instanceof JSONArray) {
            processArray((JSONArray) value, xml, name, false);
        } else if (value instanceof String) {
            processString((String) value, xml, name);
        } else if (value instanceof Number) {
            processNumber((Number) value, xml, name);
        } else if (value instanceof Boolean) {
            processBoolean((Boolean) value, xml, name);
        } else if (value == null || value == JSONObject.NULL) {
            processNull(xml, name);
        }
    }

    private void processArray(JSONArray arr, StringBuilder xml, String name, boolean isRoot) {
        String elementName = isRoot ? "root" : "array";

        xml.append("<").append(elementName);
        if (name != null && !isRoot) {
            xml.append(" name=\"").append(escapeXml(name)).append("\"");
        }
        xml.append(">\n");

        for (int i = 0; i < arr.length(); i++) {
            Object value = arr.get(i);
            processValue(value, xml, null);
        }

        xml.append("</").append(elementName).append(">\n");
    }

//    private void processPrimitive(Object value, StringBuilder xml, String name) {
//        String tag = "value";
//
//        if(name!=null){
//            xml.append("<").append(tag).append(" name=\"")
//                    .append(escapeXml(name)).append("\">");
//        } else {
//            xml.append("<").append(tag).append(">");
//        }
//
//        if (value == JSONObject.NULL){
//            xml.append("null");
//        } else {
//            xml.append(escapeXml(String.valueOf(value)));
//        }
//        xml.append("</").append(tag).append(">\n");
//    }

    private String escapeXml(String name) {
        return name.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    private void processObject(JSONObject obj, StringBuilder xml, String name, boolean isRoot) {
        String elementName = isRoot ? "root" : "object";

        xml.append("<").append(elementName);
        if (name != null && !isRoot) {
            xml.append(" name=\"").append(escapeXml(name)).append("\"");
        }
        xml.append(">\n");

        for (String key : obj.keySet()) {
            Object value = obj.get(key);
            processValue(value, xml, key);
        }

        xml.append("</").append(elementName).append(">\n");
    }

    private void processString(String value, StringBuilder xml, String name) {
        xml.append("<string");
        if (name != null) {
            xml.append(" name=\"").append(escapeXml(name)).append("\"");
        }
        xml.append(">").append(escapeXml(value)).append("</string>\n");
    }

    private void processNumber(Number value, StringBuilder xml, String name) {
        xml.append("<number");
        if (name != null) {
            xml.append(" name=\"").append(escapeXml(name)).append("\"");
        }
        xml.append(">").append(value).append("</number>\n");
    }

    private void processBoolean(Boolean value, StringBuilder xml, String name) {
        xml.append("<boolean");
        if (name != null) {
            xml.append(" name=\"").append(escapeXml(name)).append("\"");
        }
        xml.append(">").append(value).append("</boolean>\n");
    }

    private void processNull(StringBuilder xml, String name) {
        xml.append("<null");
        if (name != null) {
            xml.append(" name=\"").append(escapeXml(name)).append("\"");
        }
        xml.append("/>\n");
    }
}

package com.securin.converters;

public final class ConverterFactory {
    public static XMLJSONConverterI createXMLJSONConverter() {
        return new JsonToXmlConverter();
    }
}

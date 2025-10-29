package com.securin.converters;

import java.io.*;
import java.lang.*;
/**
 * This interface provides methods that are required for creating a converter from XML to JSON.
 */
public interface XMLJSONConverterI {
    void convertJSONtoXML(File json, File xml);
}

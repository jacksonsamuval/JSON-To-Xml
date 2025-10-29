package com.securin.converters;
import java.io.*;
import java.lang.*;

public class Main {
    public static void main(String[] args) {
        if (args.length!=2){
            System.out.println("Please enter two paths");
            System.exit(1);
        }

        String inputPath = args[0];
        String outputPath = args[1];

        File jsonFile = new File(inputPath);
        File xmlFile = new File(outputPath);

        if (!jsonFile.exists()){
            System.err.println("File Does Not Exists: " + inputPath);
            System.exit(1);
        }

        if (!jsonFile.canRead()){
            System.err.println("Not Able to Read File: " + inputPath);
            System.exit(1);
        }

        try {
            System.out.println("Converting to xml.....");
            XMLJSONConverterI xmljsonConverterI = ConverterFactory.createXMLJSONConverter();
            xmljsonConverterI.convertJSONtoXML(jsonFile,xmlFile);
            System.out.println("Successfully Converted");
        } catch (Exception e){
            System.err.println("Conversion Failed");
            System.exit(1);
        }
    }
}
package com.example;

import org.apache.commons.io.FileUtils;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;

public class App {

    public static void main(String[] args) throws IOException {

        System.out.println("SBOM Test Application Running...");

        JSONObject json = new JSONObject();
        json.put("message", "Testing SBOM generation");

        File file = new File("output.json");
        FileUtils.writeStringToFile(file, json.toString(), "UTF-8");

        System.out.println("File written successfully.");
    }
}

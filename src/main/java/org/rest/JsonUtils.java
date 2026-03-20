package org.rest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonUtils {

    public static String readJsonFile(String fileName) {
        try {
            return new String(
                    Files.readAllBytes(
                            Paths.get("src/test/resources/payloads/" + fileName)
                    )
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON file: " + fileName);
        }
    }
}

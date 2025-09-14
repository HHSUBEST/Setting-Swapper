package com.hhsu;

import java.nio.file.*;
import java.io.IOException;
import java.util.*;

public class OptionsParser {
    public static Map<String, String> loadOptions(Path optionsFile) {
        Map<String, String> settings = new HashMap<>();

        if (!Files.exists(optionsFile)) {
            System.out.println("options.txt not found: " + optionsFile);
            return settings;
        }

        try {
            for (String line : Files.readAllLines(optionsFile)) {
                if (line.trim().isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split(":", 2); // split into key:value
                if (parts.length == 2) {
                    settings.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return settings;
    }
}
package com.hhsu;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.*;
import java.io.IOException;

public class SettingSwapperConfig {
    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir().resolve("settingSwapper.txt");
    private static String copyPath = ""; // path to the copy

    // Call this to create a copy of options.txt and store the path
    public static void copyOptionsFile() {
        Path gameDir = FabricLoader.getInstance().getGameDir();
        Path optionsFile = gameDir.resolve("options.txt");

        if (!Files.exists(optionsFile)) {
            System.out.println("options.txt does not exist!");
            return;
        }

        // Decide where to save the copy
        Path copyFile = FabricLoader.getInstance().getConfigDir().resolve("settingSwapperOptions.txt");

        try {
            Files.copy(optionsFile, copyFile, StandardCopyOption.REPLACE_EXISTING);
            copyPath = copyFile.toString();
            save(); // save the path to our config
            System.out.println("Copied options.txt to: " + copyPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Save the path of the copy in mymod.txt
    public static void save() {
        try {
            Files.writeString(CONFIG_PATH, "file=" + copyPath + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Load the path of the copy from mymod.txt
    public static void load() {
        if (Files.exists(CONFIG_PATH)) {
            try {
                String line = Files.readString(CONFIG_PATH).trim();
                if (line.startsWith("file=")) {
                    copyPath = line.substring(5);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    // Get the copy as a Path
    public static Path getCopyPath() {
        return Path.of(copyPath);
    }
}
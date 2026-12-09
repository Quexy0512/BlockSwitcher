
package com.blockswitcher;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public final class ConfigManager {

    private static final Path CONFIG =
        Path.of("config", "blockswitcher.txt");

    private ConfigManager() {
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG.getParent());

            StringBuilder data = new StringBuilder();

            for (BlockReplacement replacement :
                    ReplacementManager.getAll()) {

                data.append(replacement.getSourceBlock())
                    .append("=")
                    .append(replacement.getTargetBlock())
                    .append("\n");
            }

            Files.writeString(
                CONFIG,
                data.toString(),
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void load() {
        if (!Files.exists(CONFIG)) return;

        try {
            ReplacementManager.clear();

            for (String line : Files.readAllLines(CONFIG)) {
                String[] parts = line.split("=", 2);

                if (parts.length == 2) {
                    ReplacementManager.add(
                        parts[0],
                        parts[1]
                    );
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

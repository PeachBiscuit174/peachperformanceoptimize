package de.peachbiscuit174.peachperformanceoptimize;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Lädt die Einstellungen und legt fehlende Werte an. */
public final class PeachConfig {
    private static final Path FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("peachperformanceoptimize.properties");

    /** Sortiert die Tabliste nur einmal pro Tick statt in jedem Frame. */
    public static boolean cacheTabList = true;

    private PeachConfig() {}

    public static void load() {
        Properties properties = new Properties();
        try {
            // Vorhandene Einstellungen lesen
            if (Files.exists(FILE)) {
                try (Reader reader = Files.newBufferedReader(FILE)) {
                    properties.load(reader);
                }
            }

            // Fehlt der Eintrag, gilt "true"
            cacheTabList = Boolean.parseBoolean(
                    properties.getProperty("cacheTabList", "true"));
            properties.setProperty("cacheTabList", String.valueOf(cacheTabList));

            // Datei samt Standardwerten speichern
            Files.createDirectories(FILE.getParent());
            try (Writer writer = Files.newBufferedWriter(FILE)) {
                properties.store(writer, "PeachPerformanceOptimize");
            }
        } catch (IOException | IllegalArgumentException e) {
            PeachPerformanceOptimize.LOGGER.error("Config-Fehler", e);
        }
    }
}
package de.peachbiscuit174.peachperformanceoptimize;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class PeachConfig {
	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("peachperformanceoptimize.properties");
	public static boolean cacheTabList = true;
	public static boolean limitFpsToRefreshRate = true;

	private PeachConfig() {
	}

	// Lädt die gespeicherten Einstellungen und verwendet bei Fehlern die Standardwerte.
	public static void load() {
		Properties properties = new Properties();
		if (Files.isRegularFile(PATH)) {
			try (InputStream input = Files.newInputStream(PATH)) {
				properties.load(input);
			} catch (IOException exception) {
				PeachPerformanceOptimize.LOGGER.warn("Konfiguration konnte nicht geladen werden", exception);
			}
		}
		cacheTabList = Boolean.parseBoolean(properties.getProperty("cacheTabList", "true"));
		limitFpsToRefreshRate = Boolean.parseBoolean(properties.getProperty("limitFpsToRefreshRate", "true"));
	}

	// Speichert die aktuellen Einstellungen in der Konfigurationsdatei.
	public static void save() {
		Properties properties = new Properties();
		properties.setProperty("cacheTabList", Boolean.toString(cacheTabList));
		properties.setProperty("limitFpsToRefreshRate", Boolean.toString(limitFpsToRefreshRate));
		try {
			Files.createDirectories(PATH.getParent());
			try (OutputStream output = Files.newOutputStream(PATH)) {
				properties.store(output, "Peach Performance Optimize");
			}
		} catch (IOException exception) {
			PeachPerformanceOptimize.LOGGER.warn("Konfiguration konnte nicht gespeichert werden", exception);
		}
	}
}

package me.reiner.tutorial.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ConfigReader {

    // Singleton instance
    private static ConfigReader instance;

    // Cache: filename → Properties object
    private final Map<String, Properties> cache = new HashMap<>();

    // Private constructor — prevents direct instantiation
    private ConfigReader() {}

    // Thread-safe lazy initialization
    public static synchronized ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    /**
     * Get a property value from a specific file.
     *
     * @param fileName the .properties filename (e.g. "config.properties")
     * @param key      the property key to look up
     * @return the property value as a String
     */
    public String get(String fileName, String key) {
        Properties props = loadFile(fileName);
        String value = props.getProperty(key);
        if (value == null) {
            throw new RuntimeException(
                "Key '" + key + "' not found in '" + fileName + "'"
            );
        }
        return value.trim();
    }

    /**
     * Get a property with a fallback default value (no exception thrown).
     */
    public String get(String fileName, String key, String defaultValue) {
        try {
            return get(fileName, key);
        } catch (RuntimeException e) {
            return defaultValue;
        }
    }

    /**
     * Convenience: get as int.
     */
    public int getInt(String fileName, String key) {
        return Integer.parseInt(get(fileName, key));
    }

    /**
     * Convenience: get as boolean.
     */
    public boolean getBoolean(String fileName, String key) {
        return Boolean.parseBoolean(get(fileName, key));
    }

    /**
     * Loads a .properties file from the classpath and caches it.
     */
    private Properties loadFile(String fileName) {
        if (!cache.containsKey(fileName)) {
            Properties props = new Properties();
            try (InputStream is = getClass()
                    .getClassLoader()
                    .getResourceAsStream(fileName)) {
                if (is == null) {
                    throw new RuntimeException(
                        "Properties file not found on classpath: " + fileName
                    );
                }
                props.load(is);
                cache.put(fileName, props);
            } catch (IOException e) {
                throw new RuntimeException(
                    "Failed to load properties file: " + fileName, e
                );
            }
        }
        return cache.get(fileName);
    }
}
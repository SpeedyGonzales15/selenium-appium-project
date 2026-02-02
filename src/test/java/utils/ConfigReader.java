package test.java.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Sorry, unable to find config.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getBaseUrl() {
        return getProperty("web.base.url");
    }

    public static String getBrowser() {
        return getProperty("web.browser");
    }

    public static String getAppiumServerUrl() {
        return getProperty("appium.server.url");
    }

    public static String getAppPath() {
        return getProperty("app.path");
    }

    public static String getDeviceName() {
        return getProperty("device.name");
    }

    public static String getPlatformName() {
        return getProperty("platform.name");
    }

    public static String getPlatformVersion() {
        return getProperty("platform.version");
    }
}
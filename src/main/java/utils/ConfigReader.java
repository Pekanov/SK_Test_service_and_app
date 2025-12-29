package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Утилитный класс для чтения конфигурационных параметров из config.properties
 */
public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    static {
        try {
            properties = new Properties();
            FileInputStream fileInputStream = new FileInputStream(CONFIG_PATH);
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            throw new RuntimeException("Не удалось загрузить файл конфигурации: " + CONFIG_PATH, e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getWebBaseUrl() {
        return getProperty("web.base.url");
    }

    public static String getWebBrowser() {
        return getProperty("web.browser");
    }

    public static boolean isWebHeadless() {
        return Boolean.parseBoolean(getProperty("web.headless"));
    }

    public static int getWebTimeout() {
        return Integer.parseInt(getProperty("web.timeout"));
    }

    public static String getAppiumServerUrl() {
        return getProperty("appium.server.url");
    }

    public static String getAppiumPlatformName() {
        return getProperty("appium.platform.name");
    }

    public static String getAppiumPlatformVersion() {
        return getProperty("appium.platform.version");
    }

    public static String getAppiumDeviceName() {
        return getProperty("appium.device.name");
    }

    public static String getAppiumAppPackage() {
        return getProperty("appium.app.package");
    }

    public static String getAppiumAppActivity() {
        return getProperty("appium.app.activity");
    }

    public static String getAppiumAutomationName() {
        return getProperty("appium.automation.name");
    }

    public static int getAppiumTimeout() {
        return Integer.parseInt(getProperty("appium.timeout"));
    }
}


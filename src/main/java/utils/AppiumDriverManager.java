package utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Утилитный класс для управления AppiumDriver
 */
public class AppiumDriverManager {
    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
        }
        return driver;
    }

    private static AppiumDriver createDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setPlatformName(ConfigReader.getAppiumPlatformName());
            options.setPlatformVersion(ConfigReader.getAppiumPlatformVersion());
            options.setDeviceName(ConfigReader.getAppiumDeviceName());
            options.setAppPackage(ConfigReader.getAppiumAppPackage());
            options.setAppActivity(ConfigReader.getAppiumAppActivity());
            options.setAutomationName(ConfigReader.getAppiumAutomationName());
            options.setNoReset(true);
            options.setFullReset(false);

            URL serverUrl = new URL(ConfigReader.getAppiumServerUrl());
            AndroidDriver androidDriver = new AndroidDriver(serverUrl, options);
            androidDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getAppiumTimeout()));
            
            return androidDriver;
        } catch (MalformedURLException e) {
            throw new RuntimeException("Неверный URL сервера Appium: " + ConfigReader.getAppiumServerUrl(), e);
        }
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}


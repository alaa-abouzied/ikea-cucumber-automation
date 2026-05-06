package com.ikea.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public WebDriver initDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications"); // ✅ This disables JS notification prompts
        options.addArguments("--start-maximized"); // Optional: start browser maximized
        // Disable save address / autofill / password popups
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("profile.default_content_setting_values.notifications", 2); // Block notifications
        prefs.put("credentials_enable_service", false); // Disable password manager
        prefs.put("profile.password_manager_enabled", false); // Disable password popup
        prefs.put("autofill.profile_enabled", false); // Disable address/autofill

        options.setExperimentalOption("prefs", prefs);

        tlDriver.set(new ChromeDriver(options)); // ✅ Use options here
        return getDriver();
    }

    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();
            tlDriver.remove();
        }
    }
}

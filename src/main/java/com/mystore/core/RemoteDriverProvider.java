package com.mystore.core;

import com.codeborne.selenide.WebDriverProvider;
import com.mystore.helpers.TestConfig;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

/**
 * Remote browser via Selenium Grid (default) or Selenoid (-Dremote.selenoid=true).
 */
public class RemoteDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(@NonNull Capabilities desiredCapabilities) {
        TestConfig config = TestConfig.get();
        MutableCapabilities capabilities = switch (config.browser()) {
            case CHROME -> chromeOptions(config);
            case FIREFOX -> firefoxOptions(config);
            case OPERA -> operaOptions(config);
        };
        // Blank version = take whatever the grid node has
        String version = config.remoteBrowserVersion(config.browser());
        if (!version.isBlank()) {
            capabilities.setCapability("browserVersion", version);
        }
        if (config.remoteSelenoid()) {
            capabilities.setCapability("selenoid:options", Map.of("enableVNC", true, "enableVideo", true));
        }
        try {
            return new RemoteWebDriver(new URL(config.remoteUrl()), capabilities);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid remote driver URL: " + config.remoteUrl(), e);
        }
    }

    private ChromeOptions chromeOptions(TestConfig config) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs",
                Map.of("profile.default_content_setting_values.notifications", 2));
        if (config.headless()) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    private FirefoxOptions firefoxOptions(TestConfig config) {
        FirefoxOptions options = new FirefoxOptions();
        if (config.headless()) {
            options.addArguments("-headless");
        }
        return options;
    }

    private ChromeOptions operaOptions(TestConfig config) {
        // OperaDriver never implemented the W3C WebDriver protocol, only legacy JSON
        // Wire Protocol, which Selenium 4's client cannot speak. Opera is Chromium-based,
        // so it is driven via chromedriver pointed at the Opera binary instead. Works only
        // on Selenoid with an Opera image (the official Selenium Grid has no Opera node).
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/usr/bin/opera");
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        return options;
    }
}

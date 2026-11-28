package com.mystore.core;

import com.codeborne.selenide.WebDriverProvider;
import com.mystore.helpers.TestConfig;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.Map;

/**
 * Remote browser via Selenium Grid (default) or Selenoid (-Dremote.selenoid=true).
 */
public class RemoteDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(@NonNull Capabilities desiredCapabilities) {
        TestConfig config = TestConfig.get();
        MutableCapabilities capabilities = switch (config.browser()) {
            case CHROME -> BrowserOptions.chrome(config);
            case FIREFOX -> BrowserOptions.firefox(config);
            case OPERA -> operaOptions();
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
            // URI.create(..).toURL() instead of new URL(String), deprecated since Java 20
            RemoteWebDriver driver = new RemoteWebDriver(URI.create(config.remoteUrl()).toURL(), capabilities);
            // Lets uploadFile() send local files to the remote browser
            // (Selenide does this only for drivers it creates itself)
            driver.setFileDetector(new LocalFileDetector());
            return driver;
        } catch (MalformedURLException | IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid remote driver URL: " + config.remoteUrl(), e);
        }
    }

    private ChromeOptions operaOptions() {
        // OperaDriver never implemented the W3C WebDriver protocol, only legacy JSON
        // Wire Protocol, which Selenium 4's client cannot speak. Opera is Chromium-based,
        // so it is driven via chromedriver pointed at the Opera binary instead. Works only
        // on Selenoid with an Opera image (the official Selenium Grid has no Opera node).
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(BrowserOptions.pageLoadStrategy());
        options.setBinary("/usr/bin/opera");
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        return options;
    }
}

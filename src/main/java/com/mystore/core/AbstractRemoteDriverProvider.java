package com.mystore.core;

import com.codeborne.selenide.WebDriverProvider;
import com.mystore.helpers.TestConfig;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public abstract class AbstractRemoteDriverProvider implements WebDriverProvider {

    protected abstract String getRemoteUrl();

    protected void configureChrome(ChromeOptions options) {
    }

    @Override
    public WebDriver createDriver(@NonNull Capabilities desiredCapabilities) {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        switch (TestConfig.getBrowser()) {
            case "chrome" -> {
                Map<String, Object> prefs = new HashMap<>();
                prefs.put("profile.default_content_setting_values.notifications", 2);
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("prefs", prefs);
                configureChrome(options);
                capabilities.setCapability("browserName", "chrome");
                capabilities.setCapability("browserVersion", "128.0");
                capabilities.setCapability(ChromeOptions.CAPABILITY, options);
            }
            case "firefox" -> {
                capabilities.setCapability("browserName", "firefox");
                capabilities.setCapability("browserVersion", "125.0");
            }
            case "opera" -> {
                // OperaDriver never implemented the W3C WebDriver protocol, only legacy JSON
                // Wire Protocol, which Selenium 4's client cannot speak. Opera is Chromium-based,
                // so it is driven via chromedriver pointed at the Opera binary instead, routed
                // through Selenoid's "chrome" browser entry under the "opera-109.0" version key.
                ChromeOptions options = new ChromeOptions();
                options.setBinary("/usr/bin/opera");
                options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
                configureChrome(options);
                capabilities.setCapability("browserName", "chrome");
                capabilities.setCapability("browserVersion", "opera-109.0");
                capabilities.setCapability(ChromeOptions.CAPABILITY, options);
            }
            default -> {
                capabilities.setCapability("browserName", "chrome");
                capabilities.setCapability("browserVersion", "128.0");
            }
        }

        capabilities.setCapability("selenoid:options",
                Map.of("enableVNC", true, "enableVideo", true));

        try {
            return new RemoteWebDriver(new URL(getRemoteUrl()), capabilities);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Unable to create remote driver at: " + getRemoteUrl(), e);
        }
    }
}

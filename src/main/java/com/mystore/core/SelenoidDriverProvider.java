package com.mystore.core;

import com.codeborne.selenide.WebDriverProvider;
import com.mystore.helpers.TestConfig;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Map;

public class SelenoidDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(@NonNull Capabilities desiredCapabilities) {
        TestConfig config = TestConfig.get();
        Capabilities capabilities = switch (config.browser()) {
            case CHROME -> chromeOptions(config);
            case FIREFOX -> firefoxOptions(config);
            case OPERA -> operaOptions(config);
        };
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
        options.setBrowserVersion(config.remoteBrowserVersion(Browser.CHROME));
        options.setCapability("selenoid:options", selenoidOptions());
        return options;
    }

    private FirefoxOptions firefoxOptions(TestConfig config) {
        FirefoxOptions options = new FirefoxOptions();
        if (config.headless()) {
            options.addArguments("-headless");
        }
        options.setBrowserVersion(config.remoteBrowserVersion(Browser.FIREFOX));
        options.setCapability("selenoid:options", selenoidOptions());
        return options;
    }

    private ChromeOptions operaOptions(TestConfig config) {
        // OperaDriver never implemented the W3C WebDriver protocol, only legacy JSON
        // Wire Protocol, which Selenium 4's client cannot speak. Opera is Chromium-based,
        // so it is driven via chromedriver pointed at the Opera binary instead, routed
        // through Selenoid's "chrome" browser entry under the "opera-109.0" version key.
        ChromeOptions options = new ChromeOptions();
        options.setBinary("/usr/bin/opera");
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        options.setBrowserVersion(config.remoteBrowserVersion(Browser.OPERA));
        options.setCapability("selenoid:options", selenoidOptions());
        return options;
    }

    private Map<String, Object> selenoidOptions() {
        return Map.of("enableVNC", true, "enableVideo", true);
    }
}

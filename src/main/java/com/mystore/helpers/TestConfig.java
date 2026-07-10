package com.mystore.helpers;

import com.mystore.core.Browser;
import com.mystore.core.Environment;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

/**
 * Single source of truth for all framework configuration.
 * Resolution order: system property > config.properties > built-in default.
 * Immutable after construction, so it is safe to share between parallel test threads.
 */
public final class TestConfig {

    private static final TestConfig INSTANCE = new TestConfig();

    private final Properties fileProps = new Properties();
    private final Browser browser;
    private final Environment environment;
    private final boolean headless;

    private TestConfig() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) {
                fileProps.load(is);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load config.properties", e);
        }
        browser = Browser.from(value("browser", "chrome"));
        environment = Environment.from(value("environment", "local"));
        String headlessValue = value("headless", "false");
        headless = "1".equals(headlessValue) || Boolean.parseBoolean(headlessValue);
    }

    public static TestConfig get() {
        return INSTANCE;
    }

    public Browser browser() {
        return browser;
    }

    public Environment environment() {
        return environment;
    }

    public boolean headless() {
        return headless;
    }

    public long timeoutMs() {
        return Long.parseLong(value("timeout", "10000"));
    }

    public String remoteUrl() {
        // "selenoid.url" is the legacy property name, still accepted for old CI jobs
        String legacy = System.getProperty("selenoid.url");
        return value("remote.url", legacy != null ? legacy : "http://localhost:8080/wd/hub");
    }

    public String remoteBrowserVersion(Browser browser) {
        String key = "remote.browser.version." + browser.name().toLowerCase(Locale.ROOT);
        return value(key, switch (browser) {
            case CHROME -> "128.0";
            case FIREFOX -> "125.0";
            case OPERA -> "opera-109.0";
        });
    }

    public String googleUrl() {
        return value("google.url", "https://www.google.com");
    }

    public String herokuUrl() {
        return value("herokuapp.url", "https://the-internet.herokuapp.com");
    }

    public String elmirUrl() {
        return value("elmir.url", "https://elmir.ua");
    }

    public String herokuUsername() {
        return value("heroku.username", "");
    }

    public String herokuPassword() {
        return value("heroku.password", "");
    }

    public String basicAuthUsername() {
        return value("basicauth.username", "");
    }

    public String basicAuthPassword() {
        return value("basicauth.password", "");
    }

    private String value(String key, String fallback) {
        return System.getProperty(key, fileProps.getProperty(key, fallback));
    }
}

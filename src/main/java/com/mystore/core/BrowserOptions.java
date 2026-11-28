package com.mystore.core;

import com.codeborne.selenide.Configuration;
import com.mystore.helpers.TestConfig;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.Map;

/** Browser options shared by local and remote drivers. */
final class BrowserOptions {

    private BrowserOptions() {
    }

    static ChromeOptions chrome(TestConfig config) {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(pageLoadStrategy());
        options.setExperimentalOption("prefs", Map.of(
                "profile.default_content_setting_values.notifications", 2,
                // After a login, Chrome's password manager opens its own "save password" /
                // "password found in a data breach" prompt, which swallows keyboard input
                // for the rest of the session: later setValue() calls leave fields empty
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false));
        if (config.headless()) {
            options.addArguments("--headless=new");
        }
        return options;
    }

    static FirefoxOptions firefox(TestConfig config) {
        FirefoxOptions options = new FirefoxOptions();
        options.setPageLoadStrategy(pageLoadStrategy());
        options.addPreference("signon.rememberSignons", false);
        // Form history pops up suggestions under inputs; they take the first Escape key press
        // (so e.g. a modal <dialog> needs two) and can cover elements
        options.addPreference("browser.formfill.enable", false);
        if (config.headless()) {
            options.addArguments("-headless");
        }
        return options;
    }

    /** Selenide applies Configuration.pageLoadStrategy only to drivers it creates itself. */
    static PageLoadStrategy pageLoadStrategy() {
        return PageLoadStrategy.fromString(Configuration.pageLoadStrategy);
    }
}

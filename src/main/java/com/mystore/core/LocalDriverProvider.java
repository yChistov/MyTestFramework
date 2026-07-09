package com.mystore.core;

import com.codeborne.selenide.WebDriverProvider;
import com.mystore.helpers.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;

public class LocalDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(@NonNull Capabilities desiredCapabilities) {
        return switch (TestConfig.getBrowser()) {
            case "firefox" -> WebDriverManager.firefoxdriver().create();
            case "opera" -> WebDriverManager.operadriver().create();
            default -> WebDriverManager.chromedriver().create();
        };
    }
}

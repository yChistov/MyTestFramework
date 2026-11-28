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
        TestConfig config = TestConfig.get();
        return switch (config.browser()) {
            case FIREFOX -> WebDriverManager.firefoxdriver().capabilities(BrowserOptions.firefox(config)).create();
            // OperaDriver has no supported headless mode
            case OPERA -> WebDriverManager.operadriver().create();
            case CHROME -> WebDriverManager.chromedriver().capabilities(BrowserOptions.chrome(config)).create();
        };
    }
}

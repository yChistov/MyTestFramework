package com.mystore.core;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverProvider;
import com.mystore.helpers.TestConfig;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.jspecify.annotations.NonNull;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

public class LocalDriverProvider implements WebDriverProvider {

    @Override
    public WebDriver createDriver(@NonNull Capabilities desiredCapabilities) {
        TestConfig config = TestConfig.get();
        // Selenide applies Configuration.pageLoadStrategy only to drivers it creates itself
        PageLoadStrategy pageLoadStrategy = PageLoadStrategy.fromString(Configuration.pageLoadStrategy);
        return switch (config.browser()) {
            case FIREFOX -> {
                FirefoxOptions options = new FirefoxOptions();
                options.setPageLoadStrategy(pageLoadStrategy);
                if (config.headless()) {
                    options.addArguments("-headless");
                }
                yield WebDriverManager.firefoxdriver().capabilities(options).create();
            }
            // OperaDriver has no supported headless mode
            case OPERA -> WebDriverManager.operadriver().create();
            case CHROME -> {
                ChromeOptions options = new ChromeOptions();
                options.setPageLoadStrategy(pageLoadStrategy);
                if (config.headless()) {
                    options.addArguments("--headless=new");
                }
                yield WebDriverManager.chromedriver().capabilities(options).create();
            }
        };
    }
}

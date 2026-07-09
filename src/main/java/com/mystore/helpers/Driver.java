package com.mystore.helpers;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.mystore.app.AppConfig;
import com.mystore.core.AWSSelenoidDriverProvider;
import com.mystore.core.LocalDriverProvider;
import com.mystore.core.SelenoidDriverProvider;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.time.Duration;
import java.util.Objects;

public class Driver {

    private static final Logger logger = LoggerFactory.getLogger(Driver.class);

    public static void initDriver() {
        TestConfig.initConfig();
        Configuration.pageLoadStrategy = "eager";
        Configuration.holdBrowserOpen = false;
        Configuration.screenshots = false;
        Configuration.headless = TestConfig.isHeadless();
        switch (TestConfig.getEnvironment()) {
            case "local":
                Configuration.browser = LocalDriverProvider.class.getName();
                break;
            case "docker":
                Configuration.browser = SelenoidDriverProvider.class.getName();
                break;
            case "aws":
                Configuration.browser = AWSSelenoidDriverProvider.class.getName();
                break;
            default:
                logger.warn("Unknown environment '{}', falling back to local", TestConfig.getEnvironment());
                Configuration.browser = LocalDriverProvider.class.getName();
        }
    }

    public static WebDriver currentDriver() {
        return WebDriverRunner.getWebDriver();
    }

    public static void open(String url) {
        Selenide.open(url);
    }

    public static void refresh() {
        Selenide.refresh();
    }

    public static void executeJs(String script) {
        try {
            ((JavascriptExecutor) currentDriver()).executeScript(script);
        } catch (JavascriptException e) {
            logger.warn("JavaScript execution failed: {}", e.getMessage());
        }
    }

    public static void waitForUrlContains(String urlChunk) {
        new WebDriverWait(currentDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains(urlChunk));
    }

    public static void waitForUrlDoesNotContain(String urlChunk) {
        new WebDriverWait(currentDriver(), Duration.ofSeconds(20))
                .until(driver -> !Objects.requireNonNull(driver.getCurrentUrl()).contains(urlChunk));
    }

    public static void maximize() {
        currentDriver().manage().window().maximize();
    }

    public static void changeWindowSize(int width, int height) {
        currentDriver().manage().window().setSize(new Dimension(width, height));
    }

    public static void clearAllCookies() {
        open(AppConfig.HEROKUAPP_URL);
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();
    }

    public static void close() {
        currentDriver().quit();
    }

    public static void addCookie(Cookie cookie) {
        currentDriver().manage().addCookie(cookie);
    }

    public static Cookie getCookie(String cookieName) {
        return currentDriver().manage().getCookieNamed(cookieName);
    }

    public static void deleteCookie(String cookieName) {
        currentDriver().manage().deleteCookieNamed(cookieName);
    }

    public static byte[] screenshot() {
        byte[] bytes = ((TakesScreenshot) currentDriver()).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment("screenshot", "image/png", new ByteArrayInputStream(bytes), "png");
        return bytes;
    }
}

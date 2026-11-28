package com.mystore.helpers;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.mystore.core.LocalDriverProvider;
import com.mystore.core.RemoteDriverProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class Driver {

    public static void initDriver() {
        TestConfig config = TestConfig.get();
        Configuration.pageLoadStrategy = "eager";
        Configuration.holdBrowserOpen = false;
        Configuration.screenshots = false;
        Configuration.timeout = config.timeoutMs();
        // Fixed size instead of maximize(): deterministic across local, headless and grid runs
        Configuration.browserSize = "1920x1080";
        Configuration.browser = switch (config.environment()) {
            case LOCAL -> LocalDriverProvider.class.getName();
            case REMOTE -> RemoteDriverProvider.class.getName();
        };
    }

    public static WebDriver currentDriver() {
        return WebDriverRunner.getWebDriver();
    }

    public static boolean isDriverStarted() {
        return WebDriverRunner.hasWebDriverStarted();
    }

    public static void open(String url) {
        Selenide.open(url);
    }

    public static void refresh() {
        Selenide.refresh();
    }

    public static void executeJs(String script) {
        Selenide.executeJavaScript(script);
    }

    public static void waitForUrlContains(String urlChunk) {
        webdriver().shouldHave(urlContaining(urlChunk));
    }

    public static void waitForUrlDoesNotContain(String urlChunk) {
        webdriver().shouldNotHave(urlContaining(urlChunk));
    }

    public static void changeWindowSize(int width, int height) {
        currentDriver().manage().window().setSize(new Dimension(width, height));
    }

    public static void clearAllCookies() {
        Selenide.clearBrowserCookies();
        Selenide.clearBrowserLocalStorage();
    }

    public static void close() {
        Selenide.closeWebDriver();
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
        Allure.attachment("screenshot", "image/png", new ByteArrayInputStream(bytes), AttachmentOptions.withFileExtension("png"));
        return bytes;
    }
}

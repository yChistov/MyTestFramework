package com.mystore.helpers;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.mystore.core.LocalDriverProvider;
import com.mystore.core.RemoteDriverProvider;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

public final class Driver {

    private Driver() {
    }

    public static void initDriver() {
        TestConfig config = TestConfig.get();
        Configuration.pageLoadStrategy = "eager";
        Configuration.screenshots = false;
        Configuration.timeout = config.timeoutMs();
        // Fixed size instead of maximize(): deterministic across local, headless and grid runs
        Configuration.browserSize = "1920x1080";
        Configuration.browser = switch (config.environment()) {
            case LOCAL -> LocalDriverProvider.class.getName();
            case REMOTE -> RemoteDriverProvider.class.getName();
        };
    }

    public static boolean isDriverStarted() {
        return WebDriverRunner.hasWebDriverStarted();
    }

    /** Cookies and localStorage, so the next test in the same browser starts clean. */
    public static void clearBrowserState() {
        Selenide.cookies().clear();
        Selenide.localStorage().clear();
    }

    public static void close() {
        Selenide.closeWebDriver();
    }

    public static void attachScreenshot() {
        byte[] bytes = ((TakesScreenshot) WebDriverRunner.getWebDriver()).getScreenshotAs(OutputType.BYTES);
        Allure.attachment("screenshot", "image/png", new ByteArrayInputStream(bytes),
                AttachmentOptions.withFileExtension("png"));
    }
}

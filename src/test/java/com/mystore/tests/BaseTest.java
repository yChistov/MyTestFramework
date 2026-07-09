package com.mystore.tests;

import com.codeborne.selenide.logevents.SelenideLogger;
import com.mystore.app.App;
import io.qameta.allure.selenide.AllureSelenide;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.asserts.SoftAssert;

import static com.mystore.helpers.Driver.*;

public abstract class BaseTest {

    protected App app;
    protected SoftAssert softAssert;
    protected Logger logger;

    @BeforeClass
    public void setUp() {
        initDriver();
        app = new App();
        softAssert = new SoftAssert();
        logger = LoggerFactory.getLogger(getClass());
        SelenideLogger.addListener(
                "AllureSelenide", new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterMethod
    public void clearCookies() {
        clearAllCookies();
    }

    @AfterClass
    public void tearDown() {
        close();
    }
}

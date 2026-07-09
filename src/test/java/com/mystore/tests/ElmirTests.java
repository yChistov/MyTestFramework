package com.mystore.tests;

import com.mystore.helpers.TestListener;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class ElmirTests extends BaseTest {

    @Step
    @Test(priority = 7)
    @Description(value = "Service center navigation check")
    public void serviceCenterTest() {
        app.elmirPage.open();
        app.elmirPage.closePopup();
        app.elmirPage.clickOnServiceButton();
    }
}

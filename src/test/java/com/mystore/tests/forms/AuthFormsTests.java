package com.mystore.tests.forms;

import com.mystore.app.pages.herokuapp.ForgotPasswordPage;
import com.mystore.app.pages.herokuapp.TwoFactorPage;
import com.mystore.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Feature("Forms: authentication")
public class AuthFormsTests extends BaseTest {

    @Test
    @Description("Forgot password: submitting an e-mail leads to the 'e-mail sent' page")
    public void forgotPasswordTest() {
        new ForgotPasswordPage().open()
                .retrievePassword("qa.user@example.com")
                .shouldShowEmailSent();
    }

    @Test
    @Description("Two-factor login: password, then the one-time code, opens the secure area")
    public void twoFactorLoginTest() {
        new TwoFactorPage().open()
                .login(config.herokuUsername(), config.herokuPassword())
                .shouldBeOnCodeStep()
                .enterShownCode()
                .shouldShowFlash("You logged in with two-factor authentication!")
                .shouldBeInSecureArea();
    }

    @Test
    @Description("Two-factor login: wrong password is rejected on the first step")
    public void twoFactorWrongPasswordTest() {
        new TwoFactorPage().open()
                .login(config.herokuUsername(), "wrongPassword")
                .shouldShowFlash("Your username or password is invalid!");
    }

    @Test
    @Description("Two-factor login: wrong one-time code is rejected and the code step stays open")
    public void twoFactorWrongCodeTest() {
        new TwoFactorPage().open()
                .login(config.herokuUsername(), config.herokuPassword())
                .enterCode("000000")
                .shouldShowFlash("Your code is invalid!")
                .shouldBeOnCodeStep();
    }
}

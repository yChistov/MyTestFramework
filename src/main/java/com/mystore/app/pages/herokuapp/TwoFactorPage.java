package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Allure;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/** Two forms: username/password, then the one-time code shown on the next page. */
public class TwoFactorPage extends HerokuBasePage<TwoFactorPage> {

    private final SelenideElement usernameField = $("#username");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement nextButton = $("#two-factor-login button[type=submit]");
    private final SelenideElement shownCode = $("#otp-code");
    private final SelenideElement codeField = $("#code");
    private final SelenideElement verifyButton = $("#two-factor-code button[type=submit]");
    private final SelenideElement flash = $("#flash");
    private final SelenideElement subheader = $(".subheader");

    public TwoFactorPage() {
        super("/two_factor");
    }

    public TwoFactorPage login(String username, String password) {
        // Password is deliberately kept out of report/step names
        Allure.step("Login as user: " + username);
        usernameField.setValue(username);
        passwordField.setValue(password);
        nextButton.click();
        return this;
    }

    public TwoFactorPage enterShownCode() {
        return enterCode(shownCode.shouldBe(visible).getText());
    }

    public TwoFactorPage enterCode(String code) {
        codeField.setValue(code);
        verifyButton.click();
        return this;
    }

    public TwoFactorPage shouldShowFlash(String message) {
        flash.shouldHave(text(message));
        return this;
    }

    public TwoFactorPage shouldBeOnCodeStep() {
        webdriver().shouldHave(urlContaining("/two_factor/code"));
        codeField.shouldBe(visible);
        return this;
    }

    public TwoFactorPage shouldBeInSecureArea() {
        webdriver().shouldHave(urlContaining("/two_factor/secure"));
        subheader.shouldHave(exactText("Welcome! You logged in with a password and a one-time code."));
        return this;
    }
}

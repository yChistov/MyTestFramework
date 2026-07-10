package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Allure;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage extends HerokuBasePage<LoginPage> {

    private final SelenideElement loginField = $("#username");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement signInButton = $(".radius");
    private final SelenideElement flashMessage = $("#flash");

    public LoginPage() {
        super("/login");
    }

    public SecureAreaPage login(String username, String password) {
        // Password is deliberately kept out of report/step names
        Allure.step("Login as user: " + username);
        submitCredentials(username, password);
        return new SecureAreaPage();
    }

    public LoginPage loginExpectingError(String username, String password) {
        Allure.step("Login with invalid credentials as user: " + username);
        submitCredentials(username, password);
        return this;
    }

    public LoginPage shouldShowError(String errorText) {
        flashMessage.shouldHave(text(errorText));
        return this;
    }

    private void submitCredentials(String username, String password) {
        loginField.setValue(username);
        passwordField.setValue(password);
        signInButton.click();
    }
}

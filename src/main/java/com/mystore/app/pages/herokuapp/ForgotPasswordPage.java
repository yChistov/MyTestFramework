package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class ForgotPasswordPage extends HerokuBasePage<ForgotPasswordPage> {

    private final SelenideElement emailField = $("#email");
    private final SelenideElement retrieveButton = $("#form_submit");
    private final SelenideElement content = $("#content");

    public ForgotPasswordPage() {
        super("/forgot_password");
    }

    public ForgotPasswordPage retrievePassword(String email) {
        emailField.setValue(email);
        retrieveButton.click();
        return this;
    }

    public ForgotPasswordPage shouldShowEmailSent() {
        webdriver().shouldHave(urlContaining("/email_sent"));
        content.shouldHave(text("Your e-mail's been sent!"));
        return this;
    }
}

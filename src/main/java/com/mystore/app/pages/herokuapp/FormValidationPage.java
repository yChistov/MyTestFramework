package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;

/**
 * Sign-up form: the browser validates first (required, pattern, lengths, ranges),
 * then the server can still reject it (usernames tomsmith and admin are taken).
 */
public class FormValidationPage extends HerokuBasePage<FormValidationPage> {

    private final SelenideElement usernameField = $("#username");
    private final SelenideElement emailField = $("#email");
    private final SelenideElement ageField = $("#age");
    private final SelenideElement websiteField = $("#website");
    private final SelenideElement passwordField = $("#password");
    private final SelenideElement termsCheckbox = $("#terms");
    private final SelenideElement submitButton = $("#signup button[type=submit]");
    private final SelenideElement result = $("#result");

    public FormValidationPage() {
        super("/form_validation");
    }

    public FormValidationPage fill(String username, String email, String age, String website,
                                   String password, boolean acceptTerms) {
        usernameField.setValue(username);
        emailField.setValue(email);
        ageField.setValue(age);
        websiteField.setValue(website);
        passwordField.setValue(password);
        termsCheckbox.setSelected(acceptTerms);
        return this;
    }

    public FormValidationPage submit() {
        submitButton.click();
        return this;
    }

    public FormValidationPage shouldShowResult(String expected) {
        result.shouldHave(exactText(expected));
        return this;
    }

    /** Browser validation stopped the form: nothing was sent to the server. */
    public FormValidationPage shouldNotBeSent() {
        result.shouldHave(exactText(""));
        return this;
    }

    /** Field fails browser (HTML constraint) validation. */
    public FormValidationPage shouldBeInvalid(String fieldId) {
        $("#signup #" + fieldId + ":invalid").should(exist);
        return this;
    }

    /** Field was rejected by the server. */
    public FormValidationPage shouldShowServerError(String fieldId, String message) {
        $("#" + fieldId + "-error").shouldHave(exactText(message));
        $("#" + fieldId).shouldHave(attribute("aria-invalid", "true"));
        return this;
    }
}

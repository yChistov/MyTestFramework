package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.$;

/**
 * Rating form on /shadowdom_advanced: the rating is a form-associated custom element
 * whose star buttons live in its shadow root.
 */
public class ShadowDomRatingFormPage extends HerokuBasePage<ShadowDomRatingFormPage> {

    private static final String RATING_HOST = "#rating";

    private final SelenideElement nameField = $("#rating-form #name");
    private final SelenideElement submitButton = $("#rating-form button[type=submit]");
    private final SelenideElement result = $("#form-result");

    public ShadowDomRatingFormPage() {
        super("/shadowdom_advanced");
    }

    public ShadowDomRatingFormPage enterName(String name) {
        nameField.setValue(name);
        return this;
    }

    /** @param stars 1..5 */
    public ShadowDomRatingFormPage rate(int stars) {
        star(stars).click();
        return this;
    }

    public ShadowDomRatingFormPage submit() {
        submitButton.click();
        return this;
    }

    public ShadowDomRatingFormPage shouldShowStar(int number, boolean filled) {
        star(number).shouldHave(exactText(filled ? "★" : "☆"));
        return this;
    }

    public ShadowDomRatingFormPage shouldShowResult(String expected) {
        result.shouldHave(exactText(expected));
        return this;
    }

    private SelenideElement star(int number) {
        return $(shadowCss("#star-" + number, RATING_HOST));
    }
}

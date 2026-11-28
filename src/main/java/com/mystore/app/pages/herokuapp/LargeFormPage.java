package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;

import java.util.stream.IntStream;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

/** Long form with every kind of field; the server answers with a table of what it received. */
public class LargeFormPage extends HerokuBasePage<LargeFormPage> {

    private final SelenideElement firstName = $("#first-name");
    private final SelenideElement lastName = $("#last-name");
    // Some fields have no id on purpose, only a name
    private final SelenideElement email = $("#large-form input[name=email]");
    private final SelenideElement password = $("#large-form input[name=password]");
    private final SelenideElement age = $("#large-form input[name=age]");
    private final SelenideElement country = $("#country");
    private final SelenideElement languages = $("#large-form select[name='languages[]']");
    private final SelenideElement bio = $("#bio");
    private final SelenideElement experience = $("#experience");
    private final SelenideElement experienceValue = $("#experience-value");
    private final SelenideElement terms = $("#terms");
    private final SelenideElement submitButton = $("#submit");
    private final SelenideElement resetButton = $("#large-form button[type=reset]");
    private final SelenideElement heading = $("#content h3");

    public LargeFormPage() {
        super("/large_form");
    }

    public LargeFormPage fillAccount(String first, String last, String mail, String pass) {
        firstName.setValue(first);
        lastName.setValue(last);
        email.setValue(mail);
        password.setValue(pass);
        return this;
    }

    public LargeFormPage fillDetails(String ageValue, String countryName, String about) {
        age.setValue(ageValue);
        country.selectOption(countryName);
        bio.setValue(about);
        return this;
    }

    /** Multi-select: every given option ends up selected. */
    public LargeFormPage selectLanguages(String language, String... moreLanguages) {
        languages.selectOption(language, moreLanguages);
        return this;
    }

    public LargeFormPage chooseContact(String value) {
        $("#large-form input[name=contact][value='" + value + "']").click();
        return this;
    }

    public LargeFormPage checkInterest(String value) {
        $("#large-form input[name='interests[]'][value='" + value + "']").setSelected(true);
        return this;
    }

    /** The slider starts at 5 and moves one step per arrow key. */
    public LargeFormPage increaseExperienceBy(int years) {
        IntStream.range(0, years).forEach(i -> experience.sendKeys(Keys.ARROW_RIGHT));
        return this;
    }

    public LargeFormPage shouldShowExperience(int years) {
        experienceValue.shouldHave(exactText(String.valueOf(years)));
        return this;
    }

    public LargeFormPage acceptTerms() {
        terms.setSelected(true);
        return this;
    }

    public LargeFormPage submit() {
        submitButton.click();
        heading.shouldHave(exactText("Form Submitted"));
        return this;
    }

    public LargeFormPage reset() {
        resetButton.click();
        return this;
    }

    public LargeFormPage shouldHaveSubmitted(String field, String value) {
        $x("//table[@id='submitted-data']//tr[td[1]='" + field + "']/td[2]").shouldHave(exactText(value));
        return this;
    }

    public LargeFormPage shouldHaveEmptyAccountFields() {
        firstName.shouldHave(exactValue(""));
        lastName.shouldHave(exactValue(""));
        email.shouldHave(exactValue(""));
        return this;
    }
}

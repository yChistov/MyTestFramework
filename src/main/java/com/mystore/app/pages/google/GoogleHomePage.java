package com.mystore.app.pages.google;

import com.codeborne.selenide.SelenideElement;
import com.mystore.app.pages.BasePage;
import com.mystore.helpers.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class GoogleHomePage extends BasePage<GoogleHomePage> {

    private final SelenideElement inputField = $(By.name("q"));

    public GoogleHomePage() {
        super(TestConfig.get().googleUrl(), "");
    }

    public GoogleHomePage search(String query) {
        inputField.sendKeys(query, Keys.ENTER);
        return this;
    }

    public GoogleHomePage shouldHaveSearched(String query) {
        // Asserting on the results DOM (#search) is not reliable: Google serves an
        // anti-bot interstitial to headless browsers. The URL proves the search
        // round-trip (form submit + navigation) actually happened.
        webdriver().shouldHave(urlContaining("search?q=" + query));
        return this;
    }
}

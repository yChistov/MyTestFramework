package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class SecureAreaPage extends HerokuBasePage<SecureAreaPage> {

    private final SelenideElement welcomeText = $(".subheader");

    public SecureAreaPage() {
        super("/secure");
    }

    public SecureAreaPage shouldShowWelcome(String expectedText) {
        welcomeText.shouldHave(exactText(expectedText));
        return this;
    }
}

package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.$;

public class ShadowDomPage extends HerokuBasePage<ShadowDomPage> {

    private final SelenideElement paragraph =
            $(shadowCss("p > slot", "#content > my-paragraph:nth-child(4)"));

    public ShadowDomPage() {
        super("/shadowdom");
    }

    public ShadowDomPage shouldHaveText(String expectedText) {
        paragraph.shouldHave(exactText(expectedText));
        return this;
    }
}

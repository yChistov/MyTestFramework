package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class BasicAuthPage extends HerokuBasePage<BasicAuthPage> {

    private final SelenideElement message = $(".example p");

    public BasicAuthPage() {
        super("/basic_auth");
    }

    public BasicAuthPage shouldShowMessage(String expectedText) {
        message.shouldHave(exactText(expectedText));
        return this;
    }
}

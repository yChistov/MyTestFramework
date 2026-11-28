package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class RadioButtonsPage extends HerokuBasePage<RadioButtonsPage> {

    private final SelenideElement result = $("#result");

    public RadioButtonsPage() {
        super("/radio_buttons");
    }

    public RadioButtonsPage choose(String group, String value) {
        radio(group, value).click();
        return this;
    }

    public RadioButtonsPage shouldShowSelection(String expected) {
        result.shouldHave(exactText(expected));
        return this;
    }

    public RadioButtonsPage shouldBeUnavailable(String group, String value) {
        radio(group, value).shouldBe(disabled);
        return this;
    }

    private SelenideElement radio(String group, String value) {
        return $("#radio-buttons input[name='" + group + "'][value='" + value + "']");
    }
}

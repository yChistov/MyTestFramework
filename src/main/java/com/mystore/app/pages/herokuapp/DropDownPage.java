package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class DropDownPage extends HerokuBasePage<DropDownPage> {

    private final SelenideElement dropDown = $(By.id("dropdown"));

    public DropDownPage() {
        super("/dropdown");
    }

    public DropDownPage selectOption(String value) {
        dropDown.selectOption(value);
        return this;
    }

    public DropDownPage shouldHaveSelectedOption(String expectedText) {
        dropDown.getSelectedOption().shouldHave(exactText(expectedText));
        return this;
    }
}

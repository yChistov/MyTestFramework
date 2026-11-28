package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/** Two forms whose controls change after a ~3 second delay. */
public class DynamicControlsPage extends HerokuBasePage<DynamicControlsPage> {

    private final SelenideElement checkbox = $("#checkbox-example input[type=checkbox]");
    private final SelenideElement checkboxButton = $("#checkbox-example button");
    private final SelenideElement input = $("#input-example input[type=text]");
    private final SelenideElement inputButton = $("#input-example button");
    private final SelenideElement message = $("#message");

    public DynamicControlsPage() {
        super("/dynamic_controls");
    }

    /** Clicks Remove / Add and waits until the change is done. */
    public DynamicControlsPage toggleCheckbox() {
        checkboxButton.click();
        message.shouldBe(visible);
        checkboxButton.shouldBe(enabled);
        return this;
    }

    /** Clicks Enable / Disable and waits until the change is done. */
    public DynamicControlsPage toggleInput() {
        inputButton.click();
        message.shouldBe(visible);
        inputButton.shouldBe(enabled);
        return this;
    }

    public DynamicControlsPage typeIntoInput(String text) {
        input.setValue(text);
        return this;
    }

    public DynamicControlsPage shouldShowMessage(String expected) {
        message.shouldHave(exactText(expected));
        return this;
    }

    public DynamicControlsPage checkboxShouldBePresent(boolean present) {
        if (present) {
            checkbox.should(exist);
        } else {
            checkbox.shouldNot(exist);
        }
        return this;
    }

    public DynamicControlsPage inputShouldBeEnabled(boolean isEnabled) {
        input.shouldBe(isEnabled ? enabled : disabled);
        return this;
    }

    public DynamicControlsPage inputShouldHave(String value) {
        input.shouldHave(exactValue(value));
        return this;
    }

    public DynamicControlsPage buttonsShouldRead(String checkboxButtonText, String inputButtonText) {
        checkboxButton.shouldHave(exactText(checkboxButtonText));
        inputButton.shouldHave(exactText(inputButtonText));
        return this;
    }
}

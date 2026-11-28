package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disabled;
import static com.codeborne.selenide.Condition.editable;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.readonly;
import static com.codeborne.selenide.Selenide.$;

public class ReadOnlyPage extends HerokuBasePage<ReadOnlyPage> {

    private final SelenideElement readOnlyToggle = $("#checkbox");
    private final SelenideElement textField = $("#textfield");
    private final SelenideElement alwaysReadOnlyField = $("#always-readonly");
    private final SelenideElement disabledField = $("#disabled");

    public ReadOnlyPage() {
        super("/readonly");
    }

    public ReadOnlyPage toggleReadOnly() {
        readOnlyToggle.click();
        return this;
    }

    public ReadOnlyPage typeIntoTextField(String text) {
        textField.setValue(text);
        return this;
    }

    /** Plain key presses: setValue() would refuse a read-only field instead of trying. */
    public ReadOnlyPage tryTypingIntoTextField(String text) {
        textField.sendKeys(text);
        return this;
    }

    public ReadOnlyPage textFieldShouldBeEditable() {
        textField.shouldBe(editable);
        return this;
    }

    public ReadOnlyPage textFieldShouldBeReadOnly() {
        textField.shouldBe(readonly);
        return this;
    }

    public ReadOnlyPage textFieldShouldHave(String value) {
        textField.shouldHave(exactValue(value));
        return this;
    }

    public ReadOnlyPage alwaysReadOnlyFieldShouldBeReadOnlyButEnabled() {
        alwaysReadOnlyField.shouldBe(readonly).shouldNotBe(disabled);
        return this;
    }

    public ReadOnlyPage disabledFieldShouldBeDisabled() {
        disabledField.shouldBe(disabled);
        return this;
    }
}

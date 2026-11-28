package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

/** Form inside a native modal &lt;dialog&gt; (method="dialog"). */
public class DialogPage extends HerokuBasePage<DialogPage> {

    private final SelenideElement openModalButton = $("#open-modal");
    private final SelenideElement modal = $("#modal-dialog");
    private final SelenideElement nameField = $("#modal-name");
    private final SelenideElement confirmButton = $("#modal-confirm");
    private final SelenideElement cancelButton = $("#modal-cancel");
    private final SelenideElement result = $("#result");

    public DialogPage() {
        super("/dialog");
    }

    public DialogPage openModal() {
        openModalButton.click();
        modal.shouldBe(visible);
        result.shouldHave(exactText("Modal dialog is open"));
        return this;
    }

    public DialogPage enterName(String name) {
        nameField.setValue(name);
        return this;
    }

    public DialogPage confirm() {
        confirmButton.click();
        modal.shouldBe(hidden);
        return this;
    }

    public DialogPage cancel() {
        cancelButton.click();
        modal.shouldBe(hidden);
        return this;
    }

    public DialogPage closeWithEscape() {
        nameField.pressEscape();
        modal.shouldBe(hidden);
        return this;
    }

    public DialogPage shouldShowResult(String expected) {
        result.shouldHave(exactText(expected));
        return this;
    }
}

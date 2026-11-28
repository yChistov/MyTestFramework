package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.ElementsCollection;

import static com.codeborne.selenide.Condition.checked;
import static com.codeborne.selenide.Condition.not;
import static com.codeborne.selenide.Selenide.$$;

public class CheckboxesPage extends HerokuBasePage<CheckboxesPage> {

    private final ElementsCollection checkboxes = $$("#checkboxes input[type=checkbox]");

    public CheckboxesPage() {
        super("/checkboxes");
    }

    /** @param number 1-based, as labelled on the page ("checkbox 1", "checkbox 2") */
    public CheckboxesPage setChecked(int number, boolean value) {
        checkboxes.get(number - 1).setSelected(value);
        return this;
    }

    public CheckboxesPage shouldBeChecked(int number) {
        checkboxes.get(number - 1).shouldBe(checked);
        return this;
    }

    public CheckboxesPage shouldBeUnchecked(int number) {
        checkboxes.get(number - 1).shouldBe(not(checked));
        return this;
    }
}

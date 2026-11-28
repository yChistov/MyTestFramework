package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;

public class KeyPressesPage extends HerokuBasePage<KeyPressesPage> {

    private final SelenideElement target = $("#target");
    private final SelenideElement result = $("#result");

    public KeyPressesPage() {
        super("/key_presses");
    }

    public KeyPressesPage press(CharSequence key) {
        target.press(key);
        return this;
    }

    /** @param keyName as the page names it, e.g. ENTER, ESCAPE, A */
    public KeyPressesPage shouldShowKey(String keyName) {
        result.shouldHave(exactText("You entered: " + keyName));
        return this;
    }
}

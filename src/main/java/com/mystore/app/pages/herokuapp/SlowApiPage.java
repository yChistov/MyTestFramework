package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.CollectionCondition.exactTexts;
import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

/** Form that configures a slow, failing API call (with optional client-side retries). */
public class SlowApiPage extends HerokuBasePage<SlowApiPage> {

    private final SelenideElement delayField = $("#delay");
    private final SelenideElement failField = $("#fail");
    private final SelenideElement statusSelect = $("#status");
    private final SelenideElement retryCheckbox = $("#retry");
    private final SelenideElement callButton = $("#call-api");
    private final SelenideElement statusText = $("#status-text");
    private final ElementsCollection attempts = $$("#attempts li");

    public SlowApiPage() {
        super("/slow_api");
    }

    public SlowApiPage configure(int delayMs, int failingAttempts, String errorStatus, boolean retry) {
        delayField.setValue(String.valueOf(delayMs));
        failField.setValue(String.valueOf(failingAttempts));
        statusSelect.selectOptionByValue(errorStatus);
        retryCheckbox.setSelected(retry);
        return this;
    }

    /** Submits and waits until the page has the final answer (button is enabled again). */
    public SlowApiPage callApi() {
        callButton.click();
        callButton.shouldBe(enabled);
        return this;
    }

    public SlowApiPage shouldShowStatus(String expected) {
        statusText.shouldHave(exactText(expected));
        return this;
    }

    public SlowApiPage shouldHaveAttempts(String... expected) {
        attempts.shouldHave(exactTexts(expected));
        return this;
    }
}

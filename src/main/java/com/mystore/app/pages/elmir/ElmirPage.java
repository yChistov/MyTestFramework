package com.mystore.app.pages.elmir;

import com.codeborne.selenide.SelenideElement;
import com.mystore.app.pages.BasePage;
import com.mystore.helpers.TestConfig;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

public class ElmirPage extends BasePage<ElmirPage> {

    private final SelenideElement closePopup = $("#subscribe-close");
    // Visible "Сервисный центр" tile on the homepage. The old path (hover over the
    // "Покупателям" header menu) broke when the site restructured its navigation.
    private final SelenideElement serviceCenterLink = $("a.priority-item[href*='service.elmir.ua']");

    public ElmirPage() {
        super(TestConfig.get().elmirUrl(), "/");
    }

    public ElmirPage closeSubscriptionPopupIfPresent() {
        // The subscription popup appears intermittently, so its absence is not a failure
        if (closePopup.is(visible, Duration.ofSeconds(3))) {
            closePopup.click();
        }
        return this;
    }

    public ElmirPage openServiceCenters() {
        serviceCenterLink.click();
        return this;
    }

    public ElmirPage shouldBeOnServiceCentersPage() {
        webdriver().shouldHave(urlContaining("service.elmir.ua"));
        return this;
    }
}

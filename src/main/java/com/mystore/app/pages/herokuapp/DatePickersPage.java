package com.mystore.app.pages.herokuapp;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.exactValue;
import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class DatePickersPage extends HerokuBasePage<DatePickersPage> {

    private final SelenideElement nativeResult = $("#native-result");
    private final SelenideElement widgetField = $("#widget-date");
    private final SelenideElement calendarToggle = $("#open-calendar");
    private final SelenideElement calendar = $("#calendar");
    private final SelenideElement calendarMonth = $("#calendar-month");

    public DatePickersPage() {
        super("/date_pickers");
    }

    /** @param month YYYY-MM the calendar widget opens on */
    public DatePickersPage(String month) {
        super("/date_pickers?month=" + month);
    }

    /**
     * Native pickers are drawn by the browser, and what typing into them means depends
     * on browser and OS locale. The value format itself is fixed (e.g. 2026-04-15), so set
     * it the way the picker does and fire the same input event.
     */
    public DatePickersPage setNativeValue(String fieldId, String value) {
        executeJavaScript(
                "arguments[0].value = arguments[1];"
                        + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));",
                $("#native-pickers #" + fieldId), value);
        return this;
    }

    public DatePickersPage shouldShowNativeValues(String expected) {
        nativeResult.shouldHave(exactText(expected));
        return this;
    }

    public DatePickersPage openCalendar() {
        calendarToggle.click();
        calendar.shouldBe(visible);
        return this;
    }

    public DatePickersPage shouldShowMonth(String monthAndYear) {
        calendarMonth.shouldHave(exactText(monthAndYear));
        return this;
    }

    /** @param date YYYY-MM-DD, must be in the month shown */
    public DatePickersPage pickDay(String date) {
        $("#calendar-days button[data-date='" + date + "']").click();
        calendar.shouldBe(hidden);
        return this;
    }

    public DatePickersPage shouldHavePickedDate(String date) {
        widgetField.shouldHave(exactValue(date));
        return this;
    }
}

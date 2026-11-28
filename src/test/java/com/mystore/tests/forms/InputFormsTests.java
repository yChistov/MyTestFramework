package com.mystore.tests.forms;

import com.mystore.app.pages.herokuapp.CheckboxesPage;
import com.mystore.app.pages.herokuapp.DatePickersPage;
import com.mystore.app.pages.herokuapp.DynamicControlsPage;
import com.mystore.app.pages.herokuapp.KeyPressesPage;
import com.mystore.app.pages.herokuapp.RadioButtonsPage;
import com.mystore.app.pages.herokuapp.ReadOnlyPage;
import com.mystore.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.openqa.selenium.Keys;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Feature("Forms: inputs")
public class InputFormsTests extends BaseTest {

    @Test
    @Description("Checkboxes can be checked and unchecked")
    public void checkboxesTest() {
        new CheckboxesPage().open()
                .shouldBeUnchecked(1)
                .shouldBeChecked(2)
                .setChecked(1, true)
                .setChecked(2, false)
                .shouldBeChecked(1)
                .shouldBeUnchecked(2);
    }

    @Test
    @Description("One radio per group is selected; the disabled one cannot be")
    public void radioButtonsTest() {
        new RadioButtonsPage().open()
                .shouldShowSelection("Color: blue, Sport: none")
                .choose("color", "red")
                .choose("sport", "tennis")
                .shouldShowSelection("Color: red, Sport: tennis")
                .choose("color", "green")
                .shouldShowSelection("Color: green, Sport: tennis")
                .shouldBeUnavailable("sport", "hockey");
    }

    @Test
    @Description("Text field becomes read-only on toggle and ignores typing")
    public void readOnlyToggleTest() {
        new ReadOnlyPage().open()
                .textFieldShouldBeEditable()
                .typeIntoTextField("Hello")
                .textFieldShouldHave("Hello")
                .toggleReadOnly()
                .textFieldShouldBeReadOnly()
                .textFieldShouldHave("You cannot change me")
                .tryTypingIntoTextField(" more")
                .textFieldShouldHave("You cannot change me")
                .toggleReadOnly()
                .textFieldShouldBeEditable()
                .textFieldShouldHave("I am editable");
    }

    @Test
    @Description("Read-only and disabled are different states")
    public void readOnlyVsDisabledTest() {
        new ReadOnlyPage().open()
                .alwaysReadOnlyFieldShouldBeReadOnlyButEnabled()
                .disabledFieldShouldBeDisabled();
    }

    @DataProvider(name = "keys")
    public Object[][] keys() {
        // No ENTER: in this one-field form it submits the form and reloads the page
        return new Object[][]{
                {"a", "A"},
                {"7", "7"},
                {Keys.TAB, "TAB"},
                {Keys.ESCAPE, "ESCAPE"},
                {Keys.SPACE, "SPACE"},
                {Keys.BACK_SPACE, "BACK_SPACE"},
        };
    }

    @Test(dataProvider = "keys")
    @Description("Key pressed in the input is reported by name")
    public void keyPressesTest(CharSequence key, String keyName) {
        new KeyPressesPage().open()
                .press(key)
                .shouldShowKey(keyName);
    }

    @Test
    @Description("Checkbox is removed and added back asynchronously")
    public void dynamicCheckboxTest() {
        new DynamicControlsPage().open()
                .checkboxShouldBePresent(true)
                .toggleCheckbox()
                .shouldShowMessage("It's gone!")
                .checkboxShouldBePresent(false)
                .toggleCheckbox()
                .shouldShowMessage("It's back!")
                .checkboxShouldBePresent(true)
                .buttonsShouldRead("Remove", "Enable");
    }

    @Test
    @Description("Disabled input becomes editable asynchronously")
    public void dynamicInputTest() {
        new DynamicControlsPage().open()
                .inputShouldBeEnabled(false)
                .toggleInput()
                .shouldShowMessage("It's enabled!")
                .inputShouldBeEnabled(true)
                .typeIntoInput("Now I can type")
                .inputShouldHave("Now I can type")
                .toggleInput()
                .shouldShowMessage("It's disabled!")
                .inputShouldBeEnabled(false);
    }

    @Test
    @Description("Native date/time pickers report their values in the fixed format")
    public void nativeDatePickersTest() {
        new DatePickersPage().open()
                .shouldShowNativeValues("No values yet")
                .setNativeValue("date", "2026-04-15")
                .setNativeValue("time", "09:30")
                .setNativeValue("month", "2026-04")
                .shouldShowNativeValues("date: 2026-04-15, time: 09:30, month: 2026-04");
    }

    @Test
    @Description("Calendar widget fills the read-only field with the clicked day")
    public void calendarWidgetTest() {
        new DatePickersPage("2026-04").open()
                .openCalendar()
                .shouldShowMonth("April 2026")
                .pickDay("2026-04-15")
                .shouldHavePickedDate("2026-04-15");
    }
}

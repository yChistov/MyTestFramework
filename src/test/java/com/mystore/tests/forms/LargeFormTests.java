package com.mystore.tests.forms;

import com.mystore.app.pages.herokuapp.LargeFormPage;
import com.mystore.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

@Feature("Forms: large form")
public class LargeFormTests extends BaseTest {

    @Test
    @Description("Every kind of field is submitted and echoed back by the server")
    public void submitLargeFormTest() {
        new LargeFormPage().open()
                .fillAccount("Ann", "Lee", "ann.lee@example.com", "secret123")
                .fillDetails("33", "Germany", "QA engineer")
                .selectLanguages("English", "German")
                .chooseContact("phone")
                .checkInterest("testing")
                .checkInterest("automation")
                .increaseExperienceBy(2)
                .shouldShowExperience(7)
                .acceptTerms()
                .submit()
                .shouldHaveSubmitted("first_name", "Ann")
                .shouldHaveSubmitted("last_name", "Lee")
                .shouldHaveSubmitted("email", "ann.lee@example.com")
                .shouldHaveSubmitted("password", "*********")
                .shouldHaveSubmitted("age", "33")
                .shouldHaveSubmitted("country", "de")
                .shouldHaveSubmitted("languages", "English, German")
                .shouldHaveSubmitted("bio", "QA engineer")
                .shouldHaveSubmitted("contact", "phone")
                .shouldHaveSubmitted("interests", "testing, automation")
                .shouldHaveSubmitted("experience", "7")
                .shouldHaveSubmitted("color", "#e2231a")
                .shouldHaveSubmitted("terms", "accepted")
                .shouldHaveSubmitted("form_id", "large-form");
    }

    @Test
    @Description("Reset clears what was typed")
    public void resetLargeFormTest() {
        new LargeFormPage().open()
                .fillAccount("Ann", "Lee", "ann.lee@example.com", "secret123")
                .reset()
                .shouldHaveEmptyAccountFields();
    }
}

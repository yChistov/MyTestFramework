package com.mystore.tests.forms;

import com.mystore.app.pages.herokuapp.FormValidationPage;
import com.mystore.tests.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.concurrent.ThreadLocalRandom;

@Feature("Forms: validation")
public class FormValidationTests extends BaseTest {

    private static final String VALID_EMAIL = "qa.user@example.com";
    private static final String VALID_PASSWORD = "longEnough1";

    @Test
    @Description("Valid sign-up passes browser and server validation")
    public void validSignUpTest() {
        String username = "qa" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
        new FormValidationPage().open()
                .fill(username, VALID_EMAIL, "30", "https://example.com", VALID_PASSWORD, true)
                .submit()
                .shouldShowResult("Account created for " + username);
    }

    @Test
    @Description("Server rejects a username that is already taken")
    public void usernameTakenTest() {
        new FormValidationPage().open()
                .fill("tomsmith", VALID_EMAIL, "30", "", VALID_PASSWORD, true)
                .submit()
                .shouldShowResult("Please fix the errors below")
                .shouldShowServerError("username", "Username is already taken");
    }

    @DataProvider(name = "invalidFields")
    public Object[][] invalidFields() {
        // {invalid field, username, email, age, website, password, accept terms}
        return new Object[][]{
                {"username", "ab", VALID_EMAIL, "30", "", VALID_PASSWORD, true},
                {"username", "Not_Valid", VALID_EMAIL, "30", "", VALID_PASSWORD, true},
                {"email", "qauser", "not-an-email", "30", "", VALID_PASSWORD, true},
                {"age", "qauser", VALID_EMAIL, "17", "", VALID_PASSWORD, true},
                {"website", "qauser", VALID_EMAIL, "30", "not a url", VALID_PASSWORD, true},
                {"password", "qauser", VALID_EMAIL, "30", "", "short", true},
                {"terms", "qauser", VALID_EMAIL, "30", "", VALID_PASSWORD, false},
        };
    }

    @Test(dataProvider = "invalidFields")
    @Description("Browser validation blocks the form before it reaches the server")
    public void browserValidationTest(String invalidField, String username, String email, String age,
                                      String website, String password, boolean acceptTerms) {
        new FormValidationPage().open()
                .fill(username, email, age, website, password, acceptTerms)
                .submit()
                .shouldBeInvalid(invalidField)
                .shouldNotBeSent();
    }
}

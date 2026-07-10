package com.mystore.tests;

import com.mystore.app.pages.herokuapp.AddAndRemovePage;
import com.mystore.app.pages.herokuapp.BasicAuthPage;
import com.mystore.app.pages.herokuapp.DropDownPage;
import com.mystore.app.pages.herokuapp.LoginPage;
import com.mystore.app.pages.herokuapp.ShadowDomPage;
import io.qameta.allure.Description;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HerokuAppTests extends BaseTest {

    private static final String WELCOME_TEXT = "Welcome to the Secure Area. When you are done click logout below.";
    private static final String BASIC_AUTH_TEXT = "Congratulations! You must have the proper credentials.";
    private static final String OPTION_1 = "Option 1";
    private static final int NUMBER_OF_BUTTON_CLICKS = 5;
    private static final String SHADOW_DOM_TEXT = "My default text";

    @Test
    @Description("Login with correct credentials")
    public void loginTest() {
        new LoginPage().open()
                .login(config.herokuUsername(), config.herokuPassword())
                .shouldShowWelcome(WELCOME_TEXT);
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"wrongUser", config.herokuPassword(), "Your username is invalid!"},
                {config.herokuUsername(), "wrongPassword", "Your password is invalid!"},
        };
    }

    @Test(dataProvider = "invalidCredentials")
    @Description("Login with invalid credentials shows an error")
    public void invalidLoginTest(String username, String password, String expectedError) {
        new LoginPage().open()
                .loginExpectingError(username, password)
                .shouldShowError(expectedError);
    }

    @Test
    @Description("Added buttons can all be deleted")
    public void deleteButtonTest() {
        new AddAndRemovePage().open()
                .addButtons(NUMBER_OF_BUTTON_CLICKS)
                .shouldHaveDeleteButtons(NUMBER_OF_BUTTON_CLICKS)
                .removeAllButtons()
                .shouldHaveDeleteButtons(0);
    }

    @Test
    @Description("Basic auth via URL credentials")
    public void basicAuthTest() {
        new BasicAuthPage()
                .openWithBasicAuth(config.basicAuthUsername(), config.basicAuthPassword())
                .shouldShowMessage(BASIC_AUTH_TEXT);
    }

    @Test
    @Description("Choose option from dropdown")
    public void dropDownTest() {
        new DropDownPage().open()
                .selectOption(OPTION_1)
                .shouldHaveSelectedOption(OPTION_1);
    }

    @Test
    @Description("Shadow DOM content is readable")
    public void shadowDomTest() {
        new ShadowDomPage().open()
                .shouldHaveText(SHADOW_DOM_TEXT);
    }
}

package com.mystore.tests;

import com.mystore.app.pages.google.GoogleHomePage;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class GoogleTests extends BaseTest {

    @Test
    @Description("Search submits and navigates to a results URL")
    public void googleSearchTest() {
        new GoogleHomePage().open()
                .search("google")
                .shouldHaveSearched("google");
    }
}

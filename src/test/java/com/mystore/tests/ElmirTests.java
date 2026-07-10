package com.mystore.tests;

import com.mystore.app.pages.elmir.ElmirPage;
import io.qameta.allure.Description;
import org.testng.annotations.Test;

public class ElmirTests extends BaseTest {

    @Test
    @Description("Service center navigation opens the service centers page")
    public void serviceCenterTest() {
        new ElmirPage().open()
                .closeSubscriptionPopupIfPresent()
                .openServiceCenters()
                .shouldBeOnServiceCentersPage();
    }
}

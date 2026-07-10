package com.mystore.app.pages.herokuapp;

import com.mystore.app.pages.BasePage;
import com.mystore.helpers.TestConfig;

public abstract class HerokuBasePage<T extends HerokuBasePage<T>> extends BasePage<T> {

    protected HerokuBasePage(String pagePath) {
        super(TestConfig.get().herokuUrl(), pagePath);
    }
}

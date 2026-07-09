package com.mystore.core;

import org.openqa.selenium.chrome.ChromeOptions;

public class AWSSelenoidDriverProvider extends AbstractRemoteDriverProvider {

    @Override
    protected String getRemoteUrl() {
        return "http://172.18.32.1:4444/wd/hub";
    }

    @Override
    protected void configureChrome(ChromeOptions options) {
        options.addArguments("--headless");
    }
}

package com.mystore.core;

public class SelenoidDriverProvider extends AbstractRemoteDriverProvider {

    @Override
    protected String getRemoteUrl() {
        return System.getProperty("selenoid.url", "http://localhost:8080/wd/hub");
    }
}

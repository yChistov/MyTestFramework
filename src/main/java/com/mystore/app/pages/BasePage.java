package com.mystore.app.pages;

import com.codeborne.selenide.Selenide;
import com.mystore.app.AppConfig;
import com.mystore.helpers.Trim;
import io.qameta.allure.Step;

import static com.mystore.helpers.Driver.maximize;

public abstract class BasePage {

    private final String baseUrl;
    private final String pagePath;

    protected BasePage(String pagePath) {
        this(AppConfig.HEROKUAPP_URL, pagePath);
    }

    protected BasePage(String baseUrl, String pagePath) {
        this.baseUrl = baseUrl;
        this.pagePath = pagePath;
    }

    public void open() {
        Selenide.open(buildUrl());
        maximize();
    }

    @Step("username: {username} and password: {password}")
    public void open(String username, String password) {
        String auth = username + ":" + password + "@";
        String url = baseUrl.replaceFirst("://", "://" + auth) + "/" + Trim.ltrim(pagePath, "/");
        Selenide.open(url);
        maximize();
    }

    private String buildUrl() {
        return Trim.rtrim(baseUrl, "/") + "/" + Trim.ltrim(pagePath, "/");
    }
}

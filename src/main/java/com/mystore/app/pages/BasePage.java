package com.mystore.app.pages;

import com.codeborne.selenide.Selenide;
import com.mystore.helpers.Trim;
import io.qameta.allure.Allure;

/**
 * @param <T> concrete page type, so navigation methods can return the page itself
 *            and tests can be written fluently
 */
public abstract class BasePage<T extends BasePage<T>> {

    private final String baseUrl;
    private final String pagePath;

    protected BasePage(String baseUrl, String pagePath) {
        this.baseUrl = baseUrl;
        this.pagePath = pagePath;
    }

    public T open() {
        Selenide.open(buildUrl());
        return self();
    }

    public T openWithBasicAuth(String username, String password) {
        // Credentials are deliberately kept out of report/step names
        Allure.step("Open " + pagePath + " with basic auth as user: " + username);
        String auth = username + ":" + password + "@";
        String url = Trim.rtrim(baseUrl, "/").replaceFirst("://", "://" + auth)
                + "/" + Trim.ltrim(pagePath, "/");
        Selenide.open(url);
        return self();
    }

    private String buildUrl() {
        return Trim.rtrim(baseUrl, "/") + "/" + Trim.ltrim(pagePath, "/");
    }

    @SuppressWarnings("unchecked")
    protected T self() {
        return (T) this;
    }
}

package com.mystore.app;

import com.mystore.app.pages.elmir.ElmirPage;
import com.mystore.app.pages.google.GoogleHomePage;
import com.mystore.app.pages.herokuapp.*;

public class PageBuilder {

    public static LoginPage buildLoginPage() {
        return new LoginPage("/login");
    }

    public static AddAndRemovePage buildAddAndRemovePage() {
        return new AddAndRemovePage("/add_remove_elements/");
    }

    public static BasicAuthPage buildBasicAuthPage() {
        return new BasicAuthPage("/basic_auth");
    }

    public static DropDownPage buildDropDownPage() {
        return new DropDownPage("/dropdown");
    }

    public static ShadowDomPage buildShadowDomPage() {
        return new ShadowDomPage("/shadowdom");
    }

    public static GoogleHomePage buildGoogleHomePage() {
        return new GoogleHomePage(AppConfig.GOOGLE_URL, "");
    }

    public static ElmirPage buildElmirPage() {
        return new ElmirPage(AppConfig.ELMIR_URL, "/");
    }
}

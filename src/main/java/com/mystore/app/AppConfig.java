package com.mystore.app;

import com.mystore.helpers.PropertyManager;

public class AppConfig {

    private static final PropertyManager props = PropertyManager.getInstance();

    public static final String HEROKUAPP_URL = nonNull(props.getHerokuapp(), "https://the-internet.herokuapp.com");
    public static final String GOOGLE_URL = nonNull(props.getGoogle(), "https://www.google.com");
    public static final String ELMIR_URL = nonNull(props.getElmir(), "https://elmir.ua");

    private static String nonNull(String value, String fallback) {
        return value != null && !value.isBlank() ? value : fallback;
    }
}

package com.mystore.helpers;

public class TestConfig {

    private static String browser = "chrome";
    private static String headless = "0";
    private static String environment = "local";

    public static void initConfig() {
        browser = System.getProperty("browser", "chrome");
        headless = System.getProperty("headless", "0");
        environment = System.getProperty("environment", "local");
    }

    public static String getBrowser() {
        return browser;
    }

    public static String getEnvironment() {
        return environment;
    }

    public static boolean isHeadless() {
        return "1".equals(headless);
    }
}

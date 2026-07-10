package com.mystore.core;

public enum Browser {
    CHROME, FIREFOX, OPERA;

    public static Browser from(String value) {
        try {
            return valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Unknown browser '" + value + "'. Supported: chrome, firefox, opera");
        }
    }
}

package com.mystore.helpers;

import java.util.regex.Pattern;

public final class Trim {

    private Trim() {
    }

    public static String ltrim(String string, String trimSymbol) {
        return string.replaceAll("^" + Pattern.quote(trimSymbol) + "+", "");
    }

    public static String rtrim(String string, String trimSymbol) {
        return string.replaceAll(Pattern.quote(trimSymbol) + "+$", "");
    }
}

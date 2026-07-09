package com.mystore.helpers;

import java.util.regex.Pattern;

public class Trim {

    public static String trim(String string, String trimSymbol) {
        String quoted = Pattern.quote(trimSymbol);
        String trimmed = string.replaceAll("^" + quoted + "+", "");
        return trimmed.replaceAll(quoted + "+$", "");
    }

    public static String ltrim(String string, String trimSymbol) {
        return string.replaceAll("^" + Pattern.quote(trimSymbol) + "+", "");
    }

    public static String rtrim(String string, String trimSymbol) {
        return string.replaceAll(Pattern.quote(trimSymbol) + "+$", "");
    }
}

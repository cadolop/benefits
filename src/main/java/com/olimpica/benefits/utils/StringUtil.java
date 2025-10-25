package com.olimpica.benefits.utils;

public class StringUtil {

    public static int findFirstDelimiter(String input, String... delimiters) {
        for (String delimiter : delimiters) {
            int pos = input.indexOf(delimiter);
            if (pos >= 0) return pos;
        }

        return -1;
    }

}

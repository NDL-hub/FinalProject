package util;

import java.util.Locale;

public class Util {
    public static String toTitleCase(String str) {
        String[] words = str.split(" ");
        String result = "";

        for (String word : words) {
            result += word.substring(0, 1).toUpperCase() +
            word.substring(1).toLowerCase() + " ";
        }
        return result.trim();
    }
}

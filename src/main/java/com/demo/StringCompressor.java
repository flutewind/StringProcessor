package com.demo;

import java.util.regex.Pattern;

public class StringCompressor {

    private static final Pattern ONLY_ALPHABET_LOWER_CASE = Pattern.compile("^[a-z]*$");

    public static String removeContinuousStr(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        if(input.length()==0) {
            return input;
        }
        if (!isValidInput(input)) {
            throw new IllegalArgumentException("Input must contain only lowercase alphabetic characters (a-z)");
        }
        if(input.length()<3) {
            return input;
        }

        StringBuilder sb = new StringBuilder("");

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            int j = i + 1;

            while (j < input.length() && input.charAt(j) == c) {
                j++;
            }
            int count = j - i;

            if (count < 3) {
                for (int k = 0; k < count; k++) {
                    sb.append(c);
                }
            }
            i = j-1;
        }
        //如果字符串長度大於3且還能壓縮就繼續精簡壓縮
        if(sb.toString().length()>=3 && !sb.toString().equals(input)) {
            return removeContinuousStr(sb.toString());
        } else {
            return sb.toString();
        }
    }


    public static String replaceContinuousStr(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null");
        }
        if(input.length()==0) {
            return input;
        }
        if (!isValidInput(input)) {
            throw new IllegalArgumentException("Input must contain only lowercase alphabetic characters (a-z)");
        }
        if(input.length()<3) {
            return input;
        }

        StringBuilder sb = new StringBuilder("");

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            int j = i + 1;

            while (j < input.length() && input.charAt(j) == c) {
                j++;
            }
            int count = j - i;

            if (count < 3) {
                for (int k = 0; k < count; k++) {
                    sb.append(c);
                }
            } else {
                sb.append(getPreviousChar(c));
                i = j;
            }
            i = j-1;
        }
        //如果字符串長度大於3且還能壓縮就繼續精簡壓縮
        if(sb.toString().length()>=3 && !sb.toString().equals(input)) {
            return replaceContinuousStr(sb.toString());
        } else {
            return sb.toString();
        }
    }

    private static String getPreviousChar(char c) {
        if (c >= 'a' && c <= 'z') {
            if (c == 'a') {
                return ""; // 或者 return null; 根据你的需求
            } else {
                return String.valueOf((char)(c - 1));
            }
        } else {
            throw new IllegalArgumentException("Input must be a lowercase letter a-z");
        }
    }

    private static boolean isValidInput(String s) {
        return ONLY_ALPHABET_LOWER_CASE.matcher(s).matches();
    }
}

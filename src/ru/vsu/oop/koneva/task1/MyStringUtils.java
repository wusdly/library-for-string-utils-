package ru.vsu.oop.koneva.task1;

import java.util.ArrayList;
import java.util.List;

public class MyStringUtils {

    public static String toUpperCase(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                sb.append((char) (c - 32));
            } else if (c >= 'а' && c <= 'я') {
                sb.append((char) (c - 32));
            } else if (c == 'ё') {
                sb.append('Ё');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static String toLowerCase(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append((char) (c + 32));
            } else if (c >= 'А' && c <= 'Я') {
                sb.append((char) (c + 32));
            } else if (c == 'Ё') {
                sb.append('ё');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static boolean equalsIgnoreCase(String s1, String s2) {
        if (s1 == s2) {
            return true;
        }
        if (s1 == null || s2 == null) {
            return false;
        }
        if (s1.length() != s2.length()) {
            return false;
        }

        return toLowerCase(s1).equals(toLowerCase(s2));
    }


    public static String[] split(String text, char delim) {
        if (text == null) {
            return new String[0];
        }

        List<String> parts = new ArrayList<>();
        int start = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == delim) {
                parts.add(text.substring(start, i));
                start = i + 1;
            }
        }


        parts.add(text.substring(start));

        return parts.toArray(new String[0]);
    }


    public static String join(String[] arr, String separator) {
        if (arr == null || arr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i] == null ? "null" : arr[i]);
            if (i < arr.length - 1) {
                sb.append(separator);
            }
        }
        return sb.toString();
    }


    public static String replace(String str, String target, String replacement) {
        if (str == null || target == null || target.isEmpty()) {
            return str;
        }

        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            if (i + target.length() <= str.length() &&
                    str.regionMatches(i, target, 0, target.length())) {
                result.append(replacement);
                i += target.length();
            } else {
                result.append(str.charAt(i));
                i++;
            }
        }
        return result.toString();
    }


    public static int indexOf(String str, String target) {
        if (str == null || target == null) {
            return -1;
        }
        if (target.isEmpty()) {
            return 0;
        }
        if (target.length() > str.length()) {
            return -1;
        }

        for (int i = 0; i <= str.length() - target.length(); i++) {
            if (str.regionMatches(i, target, 0, target.length())) {
                return i;
            }
        }
        return -1;
    }


    public static String format(String template, Object... args) {
        if (template == null) {
            return null;
        }
        String result = template;
        for (int i = 0; i < args.length; i++) {
            result = replace(result, "{" + i + "}",
                    args[i] == null ? "null" : args[i].toString());
        }
        return result;
    }


    public static String trim(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        int start = 0, end = str.length() - 1;

        while (start <= end && Character.isWhitespace(str.charAt(start))) {
            start++;
        }

        while (end >= start && Character.isWhitespace(str.charAt(end))) {
            end--;
        }

        return start > end ? "" : str.substring(start, end + 1);
    }


    public static String reverse(String str) {
        if (str == null) {
            return null;
        }
        char[] chars = str.toCharArray();
        for (int i = 0, j = chars.length - 1; i < j; i++, j--) {
            char tmp = chars[i];
            chars[i] = chars[j];
            chars[j] = tmp;
        }
        return new String(chars);
    }
}
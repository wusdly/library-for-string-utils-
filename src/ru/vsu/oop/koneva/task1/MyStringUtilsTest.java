package ru.vsu.oop.koneva.task1;

import java.util.Arrays;

public class MyStringUtilsTest {
    private static int passed = 0;
    private static int failed = 0;

    public static void testAll() {
        System.out.println("ТЕСТЫ\n");
        passed = 0;
        failed = 0;

        testToUpperCase();
        testToLowerCase();
        testEqualsIgnoreCase();
        testSplit();
        testJoin();
        testReplace();
        testIndexOf();
        testFormat();
        testTrim();
        testReverse();
        testNullCases();

        System.out.println("\n=== Итоги тестирования ===");
        System.out.println("Прошло: " + passed + " тестов");
        System.out.println("Упало: " + failed + " тестов");
        System.out.println(failed == 0 ? "В тестах нет ошибок" : "Ошибки");
    }

    private static boolean arraysEqual(String[] arr1, String[] arr2) {
        if (arr1 == null && arr2 == null) {
            return true;
        }
        if (arr1 == null || arr2 == null) {
            return false;
        }
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (!arr1[i].equals(arr2[i])) return false;
        }
        return true;
    }

    private static void assertTrue(boolean condition, String testName, String input, String expected, String actual) {
        if (condition) {
            System.out.println("✅ " + testName);
            if (input != null) {
                System.out.println("   ДО: " + input);
            }
            if (expected != null) {
                System.out.println("   ПОСЛЕ: " + actual);
            }
            passed++;
        } else {
            System.out.println("❌ " + testName);
            if (input != null) {
                System.out.println("   ДО: " + input);
            }
            System.out.println("   ОЖИДАЛ: " + expected);
            System.out.println("   ПОЛУЧИЛ: " + actual);
            failed++;
        }
        System.out.println();
    }

    private static void testToUpperCase() {
        assertTrue(MyStringUtils.toUpperCase("abc").equals("ABC"),
                "toUpperCase() для латиницы", "abc", "ABC", MyStringUtils.toUpperCase("abc"));
        assertTrue(MyStringUtils.toUpperCase("привет").equals("ПРИВЕТ"),
                "toUpperCase() для кириллицы", "привет", "ПРИВЕТ", MyStringUtils.toUpperCase("привет"));
        assertTrue(MyStringUtils.toUpperCase("ё").equals("Ё"),
                "toUpperCase() для буквы 'ё'", "ё", "Ё", MyStringUtils.toUpperCase("ё"));
        assertTrue(MyStringUtils.toUpperCase("123!@#").equals("123!@#"),
                "toUpperCase() для не-букв", "123!@#", "123!@#", MyStringUtils.toUpperCase("123!@#"));
    }

    private static void testToLowerCase() {
        assertTrue(MyStringUtils.toLowerCase("ABC").equals("abc"),
                "toLowerCase() для латиницы", "ABC", "abc", MyStringUtils.toLowerCase("ABC"));
        assertTrue(MyStringUtils.toLowerCase("ПРИВЕТ").equals("привет"),
                "toLowerCase() для кириллицы", "ПРИВЕТ", "привет", MyStringUtils.toLowerCase("ПРИВЕТ"));
        assertTrue(MyStringUtils.toLowerCase("Ё").equals("ё"),
                "toLowerCase() для буквы 'Ё'", "Ё", "ё", MyStringUtils.toLowerCase("Ё"));
        assertTrue(MyStringUtils.toLowerCase("123!@#").equals("123!@#"),
                "toLowerCase() для не-букв", "123!@#", "123!@#", MyStringUtils.toLowerCase("123!@#"));
    }

    private static void testEqualsIgnoreCase() {
        assertTrue(MyStringUtils.equalsIgnoreCase("Test", "test"),
                "equalsIgnoreCase() для латиницы", "\"Test\" vs \"test\"", "true", String.valueOf(MyStringUtils.equalsIgnoreCase("Test", "test")));
        assertTrue(MyStringUtils.equalsIgnoreCase("Привет", "прИвЕт"),
                "equalsIgnoreCase() для кириллицы", "\"Привет\" vs \"прИвЕт\"", "true", String.valueOf(MyStringUtils.equalsIgnoreCase("Привет", "прИвЕт")));
        assertTrue(!MyStringUtils.equalsIgnoreCase("abc", "abcd"),
                "equalsIgnoreCase() для строк разной длины", "\"abc\" vs \"abcd\"", "false", String.valueOf(MyStringUtils.equalsIgnoreCase("abc", "abcd")));
        assertTrue(MyStringUtils.equalsIgnoreCase(null, null),
                "equalsIgnoreCase() для двух null", "null vs null", "true", String.valueOf(MyStringUtils.equalsIgnoreCase(null, null)));
        assertTrue(!MyStringUtils.equalsIgnoreCase("a", null),
                "equalsIgnoreCase() для строки и null", "\"a\" vs null", "false", String.valueOf(MyStringUtils.equalsIgnoreCase("a", null)));
    }

    private static void testSplit() {
        assertTrue(arraysEqual(MyStringUtils.split("a,b,c", ','), new String[]{"a", "b", "c"}),
                "split() обычный случай", "\"a,b,c\" по ','", "[a, b, c]", Arrays.toString(MyStringUtils.split("a,b,c", ',')));
        assertTrue(arraysEqual(MyStringUtils.split("", ','), new String[]{""}),
                "split() пустая строка", "\"\" по ','", "[]", Arrays.toString(MyStringUtils.split("", ',')));
        assertTrue(arraysEqual(MyStringUtils.split("a,,b", ','), new String[]{"a", "", "b"}),
                "split() несколько разделителей подряд", "\"a,,b\" по ','", "[a, , b]", Arrays.toString(MyStringUtils.split("a,,b", ',')));
        assertTrue(arraysEqual(MyStringUtils.split(",a,b", ','), new String[]{"", "a", "b"}),
                "split() разделитель в начале", "\",a,b\" по ','", "[, a, b]", Arrays.toString(MyStringUtils.split(",a,b", ',')));
        assertTrue(arraysEqual(MyStringUtils.split("a,b,", ','), new String[]{"a", "b", ""}),
                "split() разделитель в конце", "\"a,b,\" по ','", "[a, b, ]", Arrays.toString(MyStringUtils.split("a,b,", ',')));
        assertTrue(arraysEqual(MyStringUtils.split(",,", ','), new String[]{"", "", ""}),
                "split() только разделители", "\",,\" по ','", "[, , ]", Arrays.toString(MyStringUtils.split(",,", ',')));
    }

    private static void testJoin() {
        assertTrue(MyStringUtils.join(new String[]{"a", "b", "c"}, "-").equals("a-b-c"),
                "join() базовый случай", "[\"a\", \"b\", \"c\"] с разделителем \"-\"", "a-b-c", MyStringUtils.join(new String[]{"a", "b", "c"}, "-"));
        assertTrue(MyStringUtils.join(new String[]{}, ",").equals(""),
                "join() пустой массив", "[] с разделителем \",\"", "(empty)", MyStringUtils.join(new String[]{}, ","));
        assertTrue(MyStringUtils.join(new String[]{"a", null, "c"}, ",").equals("a,null,c"),
                "join() с null элементами", "[\"a\", null, \"c\"] с разделителем \",\"", "a,null,c", MyStringUtils.join(new String[]{"a", null, "c"}, ","));
    }

    private static void testReplace() {
        assertTrue(MyStringUtils.replace("aaaa", "aa", "b").equals("bb"),
                "replace() с перекрытием", "\"aaaa\" заменить \"aa\" на \"b\"", "bb", MyStringUtils.replace("aaaa", "aa", "b"));
        assertTrue(MyStringUtils.replace("abc", "x", "y").equals("abc"),
                "replace() когда не найдено", "\"abc\" заменить \"x\" на \"y\"", "abc", MyStringUtils.replace("abc", "x", "y"));
        assertTrue(MyStringUtils.replace("ababab", "ab", "c").equals("ccc"),
                "replace() множественная замена", "\"ababab\" заменить \"ab\" на \"c\"", "ccc", MyStringUtils.replace("ababab", "ab", "c"));
        assertTrue(MyStringUtils.replace("abc", "", "y").equals("abc"),
                "replace() пустая цель", "\"abc\" заменить \"\" на \"y\"", "abc", MyStringUtils.replace("abc", "", "y"));
    }

    private static void testIndexOf() {
        assertTrue(MyStringUtils.indexOf("abcdef", "cd") == 2,
                "indexOf() обычный случай", "\"abcdef\" найти \"cd\"", "2", String.valueOf(MyStringUtils.indexOf("abcdef", "cd")));
        assertTrue(MyStringUtils.indexOf("abc", "") == 0,
                "indexOf() пустая подстрока", "\"abc\" найти \"\"", "0", String.valueOf(MyStringUtils.indexOf("abc", "")));
        assertTrue(MyStringUtils.indexOf("abc", "z") == -1,
                "indexOf() не найдено", "\"abc\" найти \"z\"", "-1", String.valueOf(MyStringUtils.indexOf("abc", "z")));
        assertTrue(MyStringUtils.indexOf("abc", "abcd") == -1,
                "indexOf() подстрока длиннее строки", "\"abc\" найти \"abcd\"", "-1", String.valueOf(MyStringUtils.indexOf("abc", "abcd")));
    }

    private static void testFormat() {
        String res = MyStringUtils.format("Hi {0}, age {1}", "Bob", 20);
        assertTrue(res.equals("Hi Bob, age 20"),
                "format() обычный случай", "\"Hi {0}, age {1}\" с [Bob, 20]", "Hi Bob, age 20", res);
        res = MyStringUtils.format("{0} + {0} = {1}", 2, 4);
        assertTrue(res.equals("2 + 2 = 4"),
                "format() повторяющиеся плейсхолдеры", "\"{0} + {0} = {1}\" с [2, 4]", "2 + 2 = 4", res);
        res = MyStringUtils.format("{0} and {1}", "one", null);
        assertTrue(res.equals("one and null"),
                "format() с null аргументом", "\"{0} and {1}\" с [one, null]", "one and null", res);
    }

    private static void testTrim() {
        assertTrue(MyStringUtils.trim("  abc ").equals("abc"),
                "trim() пробелы", "\"  abc \"", "abc", MyStringUtils.trim("  abc "));
        assertTrue(MyStringUtils.trim("\n\tabc\t").equals("abc"),
                "trim() табы и переносы", "\"\\n\\tabc\\t\"", "abc", MyStringUtils.trim("\n\tabc\t"));
        assertTrue(MyStringUtils.trim("   ").equals(""),
                "trim() только пробелы", "\"   \"", "(empty)", MyStringUtils.trim("   "));
        assertTrue(MyStringUtils.trim("").equals(""),
                "trim() пустая строка", "\"\"", "(empty)", MyStringUtils.trim(""));
        assertTrue(MyStringUtils.trim("abc").equals("abc"),
                "trim() без пробелов", "\"abc\"", "abc", MyStringUtils.trim("abc"));
    }

    private static void testReverse() {
        assertTrue(MyStringUtils.reverse("abc").equals("cba"),
                "reverse() латиница", "abc", "cba", MyStringUtils.reverse("abc"));
        assertTrue(MyStringUtils.reverse("Привет").equals("тевирП"),
                "reverse() кириллица", "Привет", "тевирП", MyStringUtils.reverse("Привет"));
        assertTrue(MyStringUtils.reverse("").equals(""),
                "reverse() пустая строка", "\"\"", "(empty)", MyStringUtils.reverse(""));
    }

    private static void testNullCases() {
        assertTrue(MyStringUtils.toUpperCase(null) == null,
                "toUpperCase() с null", "null", "null", String.valueOf(MyStringUtils.toUpperCase(null)));
        assertTrue(MyStringUtils.toLowerCase(null) == null,
                "toLowerCase() с null", "null", "null", String.valueOf(MyStringUtils.toLowerCase(null)));
        assertTrue(MyStringUtils.reverse(null) == null,
                "reverse() с null", "null", "null", String.valueOf(MyStringUtils.reverse(null)));
        assertTrue(MyStringUtils.format(null) == null,
                "format() с null", "null", "null", String.valueOf(MyStringUtils.format(null)));
        assertTrue(MyStringUtils.indexOf(null, "a") == -1,
                "indexOf() с null строкой", "null, \"a\"", "-1", String.valueOf(MyStringUtils.indexOf(null, "a")));
        assertTrue(MyStringUtils.indexOf("a", null) == -1,
                "indexOf() с null подстрокой", "\"a\", null", "-1", String.valueOf(MyStringUtils.indexOf("a", null)));
        assertTrue(arraysEqual(MyStringUtils.split(null, ','), new String[0]),
                "split() с null", "null по ','", "[]", Arrays.toString(MyStringUtils.split(null, ',')));
        assertTrue(MyStringUtils.replace(null, "a", "b") == null,
                "replace() с null строкой", "null, \"a\", \"b\"", "null", String.valueOf(MyStringUtils.replace(null, "a", "b")));
        assertTrue(MyStringUtils.join(null, "-").equals(""),
                "join() с null массивом", "null с разделителем \"-\"", "(empty)", MyStringUtils.join(null, "-"));
    }
}
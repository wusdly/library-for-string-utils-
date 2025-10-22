package ru.vsu.oop.koneva.task1;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("°˖✧◝(⁰▿⁰)◜✧˖° БИБЛИОТЕКА ДЛЯ РАБОТЫ СО СТРОКАМИ");

        String text = "яблоко,банан,апельсин";
        System.out.println("Исходная строка: " + text);

        String[] fruits = MyStringUtils.split(text, ',');
        System.out.println("split(',') ----> " + Arrays.toString(fruits));


        String[] edgeCase = MyStringUtils.split(",a,b,", ',');
        System.out.println("split(',a,b,') ----> " + Arrays.toString(edgeCase));

        System.out.println("join('|') ----> " + MyStringUtils.join(fruits, " | "));


        System.out.println("replace(\"банан\", \"киви\") ----> " +
                MyStringUtils.replace(text, "банан", "киви"));


        System.out.println("equalsIgnoreCase(\"Привет\", \"прИвЕт\") ----> " +
                MyStringUtils.equalsIgnoreCase("Привет", "прИвЕт"));


        System.out.println("indexOf(\"яблоко\", \"ло\") ----> " +
                MyStringUtils.indexOf("яблоко", "ло"));


        System.out.println("format(\"Моё имя {0}, мне {1} лет\", \"Анна\", 20) ----> " +
                MyStringUtils.format("Моё имя {0}, мне {1} лет", "Анна", 20));


        System.out.println("trim(\"  привет  \") ---->'" +
                MyStringUtils.trim("  привет  ") + "'");


        System.out.println("reverse(\"Java\") ----> " + MyStringUtils.reverse("Java"));


        System.out.println("toUpperCase(\"hello\") ----> " + MyStringUtils.toUpperCase("hello"));
        System.out.println("toLowerCase(\"ПРИВЕТ\") ----> " + MyStringUtils.toLowerCase("ПРИВЕТ"));

        System.out.println("\n---------\n");
        MyStringUtilsTest.testAll();
    }
}
package ru.netology;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static AtomicInteger countLength3 = new AtomicInteger(0);
    private static AtomicInteger countLength4 = new AtomicInteger(0);
    private static AtomicInteger countLength5 = new AtomicInteger(0);


    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        String[] texts = new String[100_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 3 + random.nextInt(3));
        }
        Thread t3 = new Thread(() -> {
            for (String text : texts) {
                if (text.length() == 3 && isPalindrome(text) && isSameCharacters(text) || isAscending(text)) {
                    countLength3.incrementAndGet();
                }
            }
        });

        Thread t4 = new Thread(() -> {
            for (String text : texts) {
                if (text.length() == 4 && isPalindrome(text) && isSameCharacters(text) || isAscending(text)) {
                    countLength4.incrementAndGet();
                }
            }
        });

        Thread t5 = new Thread(() -> {
            for (String text : texts) {
                if (text.length() == 5 && isPalindrome(text) && isSameCharacters(text) || isAscending(text)) {
                    countLength5.incrementAndGet();
                }
            }
        });

        // Запуск потоков
        t3.start();
        t4.start();
        t5.start();

        // Ждём завершения
        t3.join();
        t4.join();
        t5.join();

        System.out.println("Красивых слов длиной 3: " + countLength3.get());
        System.out.println("Красивых слов длиной 4: " + countLength4.get());
        System.out.println("Красивых слов длиной 5: " + countLength5.get());
    }
    // Генерация строки
    public static String generateText(String letters, int length) {

        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();

    }

    // Проверка на палиндром
    private static boolean isPalindrome(String text) {
        int left = 0, right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left) != text.charAt(right)) return false;
            left++;
            right--;
        }
        return true;
    }

    //Проверка все ли буквы одинаковы
    private  static boolean isSameCharacters(String text) {
        if (text == null || text.length() == 0) {
            return false;
        }
        char c = text.charAt(0);
        for (int i = 1; i < text.length(); i++) {
            if (text.charAt(i) != c) {
                return false;
            }
        }
        return true;
    }

    //Проверка символов по возрастанию
    private static boolean isAscending(String text) {
        for (int i = 0; i < text.length() - 1; i++) {
            if (text.charAt(i) >= text.charAt(i + 1)) return false;
        }
        return true;
    }
}
package ru.netology;

import java.util.concurrent.atomic.AtomicInteger;

public class Atomic {
    private static int countInt = 0;
    private static AtomicInteger countAtomic = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        Runnable task = () -> {
            for (int i = 0; i < 100_000; i++) {
                // Некорректный подсчёт с обычным int (без синхронизации)
                countInt++;

                // Корректный подсчёт с AtomicInteger
                countAtomic.incrementAndGet();
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        System.out.println("countInt (ожидается 200000, но может быть меньше): " + countInt);
        System.out.println("countAtomic (корректно = 200000): " + countAtomic.get());
    }
}

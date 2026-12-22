package com.vasanth.learntrack.test;

import com.vasanth.learntrack.util.IdGenerator;

public class AppointmentIdTest {

    public static void main(String[] args) {

        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                int id = IdGenerator.getInstance().generateId();
                System.out.println(
                        Thread.currentThread().getName() + " generated ID: " + id
                );
            }
        };

        Thread thread1 = new Thread(task, "Thread-1");
        Thread thread2 = new Thread(task, "Thread-2");
        Thread thread3 = new Thread(task, "Thread-3");

        thread1.start();
        thread2.start();
        thread3.start();
    }
}

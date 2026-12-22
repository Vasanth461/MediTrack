package com.vasanth.learntrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final IdGenerator INSTANCE = new IdGenerator();

    private final AtomicInteger counter;

    static {
        System.out.println("IdGenerator initialized.");
    }

    private IdGenerator() {
        counter = new AtomicInteger(1000);
    }

    public static IdGenerator getInstance() {
        return INSTANCE;
    }

    public int generateId() {
        return counter.incrementAndGet();
    }
}

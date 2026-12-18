package com.vasanth.learntrack.interfaces;

public interface Searchable {

    boolean matches(String keyword);

    default void printSearchResult() {
        System.out.println("Search result found.");
    }
}


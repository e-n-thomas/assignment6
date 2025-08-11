package com.hdfc.policy.models;

public interface PolicyFeatures {
    // default method example
    default boolean isLongTerm() {
        return getTermYears() >= 10;
    }

    // static method example
    static void validateTerm(int termYears) {
        if (termYears <= 0) throw new IllegalArgumentException("termYears must be > 0");
    }

    // required accessors
    int getTermYears();
}

package com.shaoyi.gateway.predicate;

import java.util.function.Predicate;

public class StringPredicate implements Predicate<String> {
    @Override
    public boolean test(String str) {
        return str == null || str.isEmpty();
    }
}

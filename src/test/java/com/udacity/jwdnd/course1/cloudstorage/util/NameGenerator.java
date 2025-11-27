package com.udacity.jwdnd.course1.cloudstorage.util;

import java.util.Random;

public class NameGenerator {

    private static final Random random = new Random();

    public static String generateName(int length) {
        int[] numbers = random.ints(length, 0, 9).toArray();
        var sb = new StringBuilder();
        for (var number : numbers) {
            sb.append(number);
        }
        return sb.toString();
    }

    public static String generateName() {
        return generateName(20);
    }

    public static String generateName(String prefix) {
        return prefix + generateName(20 - prefix.length());
    }
}

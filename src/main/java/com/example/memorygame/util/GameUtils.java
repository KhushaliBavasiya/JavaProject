package com.example.memorygame.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class GameUtils {

    private static final String[] SYMBOLS = {
            "🍎", "🍌", "🍇", "🍉",
            "🍓", "🍒", "🍍", "🥝",
            "🥑", "🍑", "🍋", "🍊",
            "🍐", "🥥", "🍪", "🍩",
            "⭐", "🎯"
    };

    private GameUtils() {
    }

    public static List<String> generatePairs(int pairCount) {
        if (pairCount < 1) {
            throw new IllegalArgumentException("pairCount must be greater than zero");
        }
        if (pairCount > SYMBOLS.length) {
            throw new IllegalArgumentException("pairCount exceeds available symbols");
        }

        List<String> values = new ArrayList<>(pairCount * 2);
        for (int i = 0; i < pairCount; i++) {
            values.add(SYMBOLS[i]);
            values.add(SYMBOLS[i]);
        }
        return values;
    }

    public static void shuffle(List<?> items) {
        Collections.shuffle(items);
    }
}

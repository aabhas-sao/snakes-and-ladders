package org.example;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    int start = 1;
    int end = 6;

    int rollDice() {
        return ThreadLocalRandom.current().nextInt(start, end + 1);
    }
}

package org.example;

import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class Board {
    int size;
    Map<Integer, Jumper> jumpers;
    Dice dice;
    int destination;

    Board(int n, List<Jumper> jumpersList) {
        size = n;
        jumpers = new HashMap<>();
        dice = new Dice();
        destination = size * size - 1;

        for (Jumper jumper: jumpersList) {
            addJumper(jumper);
        }
    }

    void addJumper(Jumper jumper) {
        // overriding snakes, latest pos counts
        jumpers.put(jumper.from, jumper);
    }

    void movePlayer(Player player, Map<Integer, Integer> playerPosition) {
        int initialPosition = playerPosition.get(player.id);

        int steps = dice.rollDice();
        int position = playerPosition.get(player.id) + steps;

        if (position > destination) {
            log.info("Player {} got {} on dice, need {} to win", player.id, steps, destination - initialPosition);
            return;
        }

        while (jumpers.containsKey(position)) {
            Jumper jumper = jumpers.get(position);
            if (jumper.type.equals(JumperType.SNAKE)) {
                log.info("Ooops, Player {} got bitten by a snake at {}", player.id, position);
                break;
            } else if (jumper.type.equals(JumperType.LADDER)) {
                log.info("Player {} climbed the ladder jumping {} steps", player.id, jumper.to - jumper.from + 1);
            }
            position = jumper.to + dice.rollDice();
            if (position > destination) {
                log.info("Player {} got {} on dice, need {} to win", player.id, steps, destination - jumper.to);
                position = jumper.to;
                break;
            }
        }

        playerPosition.put(player.id, position);
        log.info("Player {} moved from: {} to: {}", player.id, initialPosition, position);
    }
}

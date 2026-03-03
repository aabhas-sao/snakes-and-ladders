package org.example;

import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class Main {
    static void main() {
        List<Jumper> jumpersList = List.of(
                new Jumper(JumperType.SNAKE, 12, 1),
                new Jumper(JumperType.LADDER, 5, 58)
        );

        new Game(8, 4, jumpersList);
    }
}

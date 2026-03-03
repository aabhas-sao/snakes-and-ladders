package org.example;

import lombok.extern.slf4j.Slf4j;

import java.util.*;

@Slf4j
public class Game {
    int id;
    GameStatus status;
    Board board;
    Map<Integer, Integer> playerPosition;
    List<Player> leaderBoard;
    Deque<Player> players;

    Game(int boardSize, int playersSize, List<Jumper> jumperList) {
        board = new Board(boardSize, jumperList);
        players =  new LinkedList<>();
        leaderBoard = new ArrayList<>();
        playerPosition = new HashMap<>();

        for (int i = 0; i < playersSize; i++) {
            addPlayer(new Player(i));
        }

        startGame();
    }

    void addPlayer(Player player) {
        players.add(player);
        playerPosition.put(player.id, 0);
    }

    void removePlayer(Player player) {
        players.remove(player);
    }

    void startGame() {
        log.info("Starting Game");

        while (!players.isEmpty()) {
            Player player = players.getFirst();
            log.info("Player {}'s turn", player.id);
            board.movePlayer(player, playerPosition);

            if (playerPosition.get(player.id) == board.size* board.size-1) {
                log.info("Player {} won, removing from turns", player.id);
                leaderBoard.add(players.removeFirst());
                continue;
            }

            players.addLast(players.removeFirst());
        }

        log.info("Final Leaderboard");

        for (int i = 1; i < leaderBoard.size(); i++) {
            log.info("#{} is Player {}", i, leaderBoard.get(i).id);
        }
    }
}

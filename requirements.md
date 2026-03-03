## Functional Requirements.
- Multiple players upt to n
- Storing states of ladders, snakes, current positions of players
- Track turns, move players, ladders, snake bites.
- Track winners

## Non Functional Requirements
- Low Latency (if online multiplayer)

## Entities

- Player
  - int id
  - String name
- Game
  - int id
  - List<Player> players;
  - enum state;
  - List<Player> leaderBoard;
  - void joinGame(Player player)
  - void leaveGame(Player player)
  - Board board
- Board
  - int id;
  - int size;
  - Map<int, Bridge> bridges; // obstacles or ladders
  - Map<int, int> playerPositions;
  - void movePlayer(Player player, int steps)
  - int getPlayerTurn()
  - void executeTurn()
- Obstacles, Ladders
- Dice
  - int start;
  - int end;
  - int rollDice();

- not implementing below to keep things simple for now
- TurnManager
- MovementManager

User clicks start game, this creates new Game, new board, select no of playsrs, players are 
added to the game, game begins state changes -> users take turn roll dice and moves, 
on reaching last n player wins, we can terminate the game or keep continuing till last player is left

- should we allow ladder on ladder, or snake on ladder
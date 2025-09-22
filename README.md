# Snake and Ladder Game

An extensible, clean Java implementation of the classic Snake and Ladder game. It showcases Strategy, Factory, and Builder patterns, with a simple CLI demo and clear package structure.

## Features

- Strategy-driven rules: plug in winning and killing behaviors
- Two winning modes: Default (reach/exceed) and Exact Match (land exactly)
- Optional player interaction: share squares or send opponents back to start
- Builder-based configuration with sensible defaults
- Clean, modular packages for easy navigation

## Project Structure

```
src/main/java/com/game/
├── core/           # Core game logic (Game, Board, Dice)
├── entities/       # Game entities (Player, Transport, Snake, Ladder)
├── strategies/     # Strategy implementations
│   ├── winning/    # Winning condition strategies
│   └── killing/    # Player interaction strategies
└── factories/      # Factory classes for strategy creation
```

## UML Class Diagram

The diagram below captures the LLD and highlights how the patterns fit together.

![UML Class Diagram](GameUMLMermaid.png)

Mermaid (text UML):

```mermaid
classDiagram
    direction LR

    class Game {
      -Board board
      -List~Player~ players
      -Map~Player, Integer~ playerPositions
      -Dice dice
      -WinningStrategy winningStrategy
      -KillingStrategy killingStrategy
      -int currentPlayerIndex
      -boolean isGameOver
      +start()
      +builder() Builder
    }

    class Game.Builder {
      -int size
      -List~Player~ players
      -List~Transport~ transports
      -Dice dice = SixSidedDice
      -WinningStrategy winningStrategy = DefaultWinningStrategy
      -KillingStrategy killingStrategy = DefaultKillingStrategy
      -boolean randomLayoutSet
      -boolean manualLayoutUsed
      +withPlayers(List~Player~)
      +withRandomLayout(int)
      +withSnakes(List~Snake~)
      +withLadders(List~Ladder~)
      +withWinningStrategy(WinningStrategy)
      +withKillingStrategy(KillingStrategy)
      +build() Game
    }

    class Board {
      -int size
      -Map~Integer, Transport~ transports
      +getSize() int
      +getTransportAt(int) Optional~Transport~
    }

    class Dice {
      <<interface>>
      +roll() int
    }
    class SixSidedDice {
      +roll() int
    }

    class Player {
      <<abstract>>
      -String name
      +getName() String
    }
    class HumanPlayer {
    }

    class Transport {
      <<interface>>
      +getStart() int
      +getEnd() int
      +getEntityType() TransportType
    }
    class Snake {
      -int start
      -int end
    }
    class Ladder {
      -int start
      -int end
    }
    enum TransportType {
      SNAKE
      LADDER
    }

    class WinningStrategy {
      <<interface>>
      +hasWon(int,int) boolean
      +calculateNewPosition(int,int,int) int
    }
    class DefaultWinningStrategy {
    }
    class ExactMatchWinningStrategy {
    }
    enum WinningStrategyType {
      DEFAULT
      EXACT_MATCH
    }

    class KillingStrategy {
      <<interface>>
      +apply(Player,int,Map~Player,Integer~)
    }
    class DefaultKillingStrategy {
    }
    class StartAgainKillingStrategy {
    }
    enum KillingStrategyType {
      DEFAULT
      START_AGAIN
    }

    Game --> Board
    Game o--> Player
    Game --> Dice
    Game --> WinningStrategy
    Game --> KillingStrategy
    SixSidedDice ..|> Dice
    HumanPlayer --|> Player
    Snake ..|> Transport
    Ladder ..|> Transport
    Board --> Transport
    DefaultWinningStrategy ..|> WinningStrategy
    ExactMatchWinningStrategy ..|> WinningStrategy
    DefaultKillingStrategy ..|> KillingStrategy
    StartAgainKillingStrategy ..|> KillingStrategy
```

## How to Run

1) Compile

```bash
javac -d target -cp . src/main/java/com/game/**/*.java
```

If your shell does not expand `**`, use:

```bash
find src/main/java -name "*.java" > sources.txt && javac -d target @sources.txt
```

2) Run

- Simple defaults:

```bash
java -cp target com.game.SimpleGameDemo
```

- Custom strategies:

```bash
java -cp target com.game.GameDemo
```

## Design Patterns Used

- Strategy: pluggable winning and killing logic
- Factory: type-safe creation of strategies
- Builder: fluent, flexible game setup with defaults

## Game Rules

- Players take turns rolling a die and moving forward
- Landing on a ladder moves you up; a snake moves you down
- Winning condition depends on selected strategy (default or exact match)
- Optional “killing” behavior when players share a square


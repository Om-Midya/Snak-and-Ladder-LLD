package com.game;

import com.game.core.Game;
import com.game.entities.HumanPlayer;
import com.game.entities.Player;
import java.util.List;

public class SimpleGameDemo {
    public static void main(String[] args) {
        List<Player> players = List.of(
                new HumanPlayer("Alice"),
                new HumanPlayer("Bob")
        );

        Game game = Game.builder()
                .withPlayers(players)
                .withRandomLayout(100)
                .build();

        game.start();
    }
}


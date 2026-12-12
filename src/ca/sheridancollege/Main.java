package ca.sheridancollege;

import ca.sheridancollege.core.CardFactory;
import ca.sheridancollege.core.Deck;
import ca.sheridancollege.game.Bet;
import ca.sheridancollege.game.BjGame;
import ca.sheridancollege.game.BjPlayer;
import ca.sheridancollege.game.Hand;
import ca.sheridancollege.project.Player;

import javax.swing.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BjGame game = new BjGame("Blackjack!!!");

        if (game.getPlayers().isEmpty()) {
            System.out.println("No players!");
        }

        for (Player player : game.getPlayers()) {
            System.out.println(player.toString());
        }

        game.gameMenu();

//        System.out.println(game.getPlayers().getFirst().toString());
//
//        System.out.println(deck);
//
//        System.out.println("\n\nYOU DREW:\n" + deck.draw() + "\n");
    }
}

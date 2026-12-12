package ca.sheridancollege.game;

import ca.sheridancollege.core.CardFactory;
import ca.sheridancollege.core.Deck;
import ca.sheridancollege.project.Game;
import ca.sheridancollege.project.Player;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class BjGame extends Game {
    private BjPlayer player;
    private BjDealer dealer;
    private Deck deck = CardFactory.createDeck();

    public BjGame(String givenName) {
        super(givenName);

        this.player = initPlayer();
        super.setPlayers(new ArrayList<>(List.of(this.player)));

        this.player.getHand().getFirst().addCard(deck.draw());
        this.player.getHand().getFirst().addCard(deck.draw());
    }

    private BjPlayer initPlayer() {
        String playerName = JOptionPane.showInputDialog("Enter your name: ");

        Bet bet = new Bet(
                Double.parseDouble(
                        JOptionPane.showInputDialog("Enter your bet: ")
                )
        );

        return new BjPlayer(playerName, bet, deck);
    }

    public Player getDealer() {
        return new BjDealer();
    }

    public BjPlayer getPlayer() {
        return player;
    }

    public int gameMenu() {


        System.out.println("Please select an option: ");
        System.out.println("1. Hit");
        System.out.println("2. Stand");
        System.out.println("3. Split");
        System.out.println("4. Double Down");
        System.out.println("5. Exit");
        int choice = Integer.parseInt(JOptionPane.showInputDialog("Choose an option: "));

        if (choice < 1 || choice >= 5) {
            System.out.println("Invalid choice. Please try again.");
            return gameMenu();
        }
        return choice;
    }

    @Override
    public void play() {
        this.getPlayer().play();
    }

    @Override
    public void declareWinner() {

    }
}

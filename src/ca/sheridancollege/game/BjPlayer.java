package ca.sheridancollege.game;

import ca.sheridancollege.core.BjCard;
import ca.sheridancollege.core.Deck;
import ca.sheridancollege.core.Move;
import ca.sheridancollege.project.Player;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;


public class BjPlayer extends Player {
    // If we are to let players split,
    // we will need to store multiple hands
    private List<Hand> hand;
    private Deck deck;
//    private Bet bet;

    public BjPlayer(String name, Bet bet, Deck deck) {
        super(name);
        this.hand = new ArrayList<>();      // Here we are instantiating a new hand
        this.hand.add(new Hand(bet));          // as a list (array in particular) containing a single new hand
        this.deck = deck;
    }

    public Move gameMenu() {
        return (Move) JOptionPane.showInputDialog(
                null,
                "Choose your move:",
                "Blackjack",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Move.values(),
                Move.HIT
        );
    }

    // Here I am overriding the abstract method from our Parent (Player) class
    // to serve as the main game loop from the Players pov, simply to prompt user
    // for input (Move) and then act accordingly.
    @Override
    public void play() {

        Move move = gameMenu();

        System.out.println("You chose: " + move);
        switch (move) {
            case Move.HIT:
                // Request another card
                hand.get(0).addCard(deck.draw());
                hand.toString();
                break;

            case Move.STAND:
                // End this player's turn
                break;

            case Move.DOUBLE_DOWN:
                // Double wager and draw one final card
                hand.getFirst().getBet().doubleDown();
                break;

            case Move.SPLIT:
                // Split a pair into two hands
                setHand(this.hand.getFirst().split());
                break;

            case Move.QUIT:
                System.exit(0);
                break;
        }
    }

    public Bet getBet() {
        return hand.get(0).getBet();
    }

    public List<Hand> getHand() {
        return hand;
    }

    public void setHand(List<Hand> hand) {
        this.hand = hand;
    }

    public void hit(BjCard card) {
        hand.getFirst().addCard(card);
    }

    public String toString() {
        String playerString = "";
        playerString += "Player: " + this.getPlayerID() + "\n";
        playerString += "Bet: " + this.getBet() + "\n";
        playerString += "Hand: " + this.getHand() + "\n";
        return playerString;
    }

}

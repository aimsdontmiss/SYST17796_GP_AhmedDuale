package ca.sheridancollege.game;

import ca.sheridancollege.core.Move;
import ca.sheridancollege.project.Player;

import javax.swing.*;
import java.util.List;


public class BjPlayer extends Player {
    // If we are to let players split,
    // we will need to store multiple hands
    private List<Hand> hand;
    private Bet bet;

    public BjPlayer(String name, Bet bet) {
        super(name);
        this.hand = List.of(new Hand[]{new Hand()});  // Here we are instantiating a new hand
        this.bet = bet;                               // as a list (array in particular) containing a single new hand
    }

    // Here I am overriding the abstract method from our Parent (Player) class
    // to serve as the main game loop from the Players pov, simply to prompt user
    // for input (Move) and then act accordingly.
    @Override
    public void play() {
        Move move = (Move) JOptionPane.showInputDialog(
                null,
                "Choose your move:",
                "Blackjack",
                JOptionPane.QUESTION_MESSAGE,
                null,
                Move.values(),
                Move.HIT
        );

        switch (move) {
            case Move.HIT:
                // Request another card
                break;

            case Move.STAND:
                // End this player's turn
                break;

            case Move.DOUBLE_DOWN:
                // Double wager and draw one final card
                break;

            case Move.SPLIT:
                // Split a pair into two hands
                break;
        }
    }

    public Bet getBet() {
        return bet;
    }

    public List<Hand> getHand() {
        return hand;
    }

    public String toString() {
        String playerString = "";
        playerString += "Player: " + this.getPlayerID() + "\n";
        playerString += "Bet: " + this.getBet() + "\n";
        playerString += "Hand: " + this.getHand() + "\n";
        return playerString;
    }

}

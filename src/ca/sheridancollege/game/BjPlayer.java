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
    private Hand hand;
    private Deck deck;
//    private Bet bet;

    public BjPlayer(String name, Bet bet, Deck deck) {
        super(name);
        this.hand = new Hand(bet);      // Here we are instantiating a new hand
//        this.hand.add(new Hand(bet));          // as a list (array in particular) containing a single new hand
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

        while (!hand.isStand() && !hand.isBust() && !hand.isBlackjack()) {

            Move move = gameMenu();


            System.out.println("You chose: " + move);

            switch (move) {

                case Move.HIT:
                    hand.addCard(deck.draw());
//                    System.out.println(hand);
                    break;

                case Move.STAND:
                    hand.stand();
                    break;

                case Move.QUIT:
                    System.exit(0);
                    break;
            }

//            System.out.println("Your current hand is: " + hand);

            if (hand.isBust()) {
                System.out.println("You busted!");
            }

            if (hand.isBlackjack()) {
                System.out.println("You got Blackjack!");
            }

            if (hand.isStand()) {
                return;
            }
        }


    }

    public Bet getBet() {
        return hand.getBet();
    }

    public Hand getHand() {
        return hand;
    }

    public void setHand(Hand hand) {
        this.hand = hand;
    }

    public void hit(BjCard card) {
        hand.addCard(card);
    }

    public String toString() {
        String playerString = "";
        playerString += "Player:    " + this.getPlayerID() + "\n";
        playerString += "Bet:       " + this.getBet() + "\n";
        playerString += this.getHand();
        return playerString;
    }

}

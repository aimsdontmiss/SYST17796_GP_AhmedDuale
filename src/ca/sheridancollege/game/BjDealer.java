package ca.sheridancollege.game;

import ca.sheridancollege.core.Deck;
import ca.sheridancollege.project.Player;

public class BjDealer extends Player {
    private Hand hand;
    private Deck deck;

    public BjDealer(Deck deck) {
        super("Dealer");
        this.deck = deck;
        this.hand = new Hand(new Bet(0));
    }

    public Hand getHand() {
        return hand;
    }

    @Override
    public void play() {
        while (this.hand.getScore() < 17 && !this.hand.isBust()) {
            this.hand.addCard(this.deck.draw());
            System.out.println(this.hand);
        }
    }

    public String toString() {
        String playerString = "";
        playerString += "Dealer:    " + this.getPlayerID() + "\n";
        playerString += this.getHand();
        return playerString;
    }
}

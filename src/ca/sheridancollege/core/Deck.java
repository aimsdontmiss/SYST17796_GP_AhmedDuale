package ca.sheridancollege.core;

import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;

public class Deck extends GroupOfCards {

    public Deck()
    {
        super(52);
        for (CardSuit suit : CardSuit.values()) {
            for (CardRank rank : CardRank.values()) {
                this.showCards().add(new BjCard(suit, rank));
            }
        }
        super.shuffle();
    }

    public BjCard draw() {

        return (BjCard) this.showCards().remove(0);
    }

    @Override
    public String toString() {
        String deckString = "";

        for (Card card : this.showCards()) {
            deckString += card.toString();
        };
        return deckString;
    }


}

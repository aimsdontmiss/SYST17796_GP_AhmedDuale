package ca.sheridancollege.core;

import ca.sheridancollege.project.Card;

public class BjCard extends Card {

    private final CardSuit suit;
    private final CardRank rank;

    private int value;

    public BjCard(CardSuit suit, CardRank rank)
    {
        this.suit = suit;
        this.rank = rank;
        this.value = rank.getValue();
    }

    public CardSuit getSuit()
    {
        return suit;
    }

    public CardRank getRank()
    {
        return rank;
    }

    public int getValue()
    {
        return value;
    }

    private void setValue(int value)
    {
        this.value = value;
    }


    @Override
    public String toString() {
        return "\n\n\tCard:    " + rank + " of " + suit + "\n" + "\tValue:   " + value + "\n";
    }
}

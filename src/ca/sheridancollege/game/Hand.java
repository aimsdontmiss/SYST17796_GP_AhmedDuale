package ca.sheridancollege.game;

import ca.sheridancollege.core.BjCard;
import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;
import ca.sheridancollege.project.Player;

public class Hand extends GroupOfCards {
    private int score;

    public Hand()
    {
        super(52);
    }

    public void addCard(BjCard card) {

        this.showCards().add(card);
        this.calculateScore();
    }

    private void calculateScore() {
        int total = 0;

        for (Card card : showCards()) {

            BjCard bjCard = (BjCard) card;
            total += bjCard.getRank().getValue();

        }
        this.score = total;
    }

    public int getScore() {
        return score;
    }

    private void hit(BjCard card) {
        this.addCard(card);
    }

    private void stand() {
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Card card : this.showCards()) {
            sb.append(card.toString());
        }
        return sb.toString();
    }
}

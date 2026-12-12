package ca.sheridancollege.game;

import ca.sheridancollege.core.BjCard;
import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;
import ca.sheridancollege.project.Player;

import java.util.ArrayList;
import java.util.List;

public class Hand extends GroupOfCards {
    private int score;
    private Bet bet;

    public Hand(Bet bet)
    {
        super(52);
        this.bet = bet;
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

    public Bet getBet() {
        return bet;
    }


    public List<Hand> split() {
        ArrayList<Hand> hands = new ArrayList<>();

        hands.add(new Hand(bet.split()));
        hands.add(new Hand(bet.split()));

        return hands;
    }

    private void stand() {
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Card card : this.showCards()) {
            sb.append(card.toString());
        }
        String score = "\n\tScore:  " + this.getScore() + "\n\n";
        sb.append(score);
        return sb.toString();
    }
}

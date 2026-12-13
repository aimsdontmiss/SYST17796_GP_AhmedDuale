package ca.sheridancollege.game;

import ca.sheridancollege.core.BjCard;
import ca.sheridancollege.core.CardRank;
import ca.sheridancollege.project.Card;
import ca.sheridancollege.project.GroupOfCards;

import java.util.ArrayList;
import java.util.List;

public class Hand extends GroupOfCards {
    private int score;
    private Bet bet;

    private boolean stand;
    private boolean bust;
    private boolean blackjack;

    public Hand(Bet bet)
    {
        super(52);
        this.bet = bet;
    }

    public void addCard(BjCard card) {

        this.showCards().add(card);
        this.calculateScore();

        if (this.getScore() > 21) {
            this.bust();
        }
//        this.toString();
    }

//    private void calculateScore() {
//        int total = 0;
//
//        for (Card card : showCards()) {
//
//            BjCard bjCard = (BjCard) card;
//            total += bjCard.getRank().getValue();
//
//        }
//        this.score = total;
//    }

    private void calculateScore() {
        int total = 0;
        int aceCount = 0;

        for (Card card : showCards()) {
            BjCard bjCard = (BjCard) card;

            total += bjCard.getRank().getValue();

            if (bjCard.getRank() == CardRank.ACE) {
                aceCount++;
            }
        }

        while (total <= 11 && aceCount > 0) {
            total += 10;
            aceCount--;
        }

        this.score = total;
    }

    public int getScore() {
        return score;
    }

    public Bet getBet() {
        return bet;
    }

    public void stand() {
        this.stand = true;
    }

    public void bust() {
        this.bust = true;
    }

    public void blackjack() {
        this.blackjack = true;
    }

    public boolean isStand() {
        return stand;
    }

    public boolean isBust() {
        return bust;
    }

    public boolean isBlackjack() {
        return blackjack;
    }

    public List<Hand> split() {
        ArrayList<Hand> hands = new ArrayList<>();

        hands.add(new Hand(bet.split()));
        hands.add(new Hand(bet.split()));

        return hands;
    }




    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("Hand: ");

        for (Card card : this.showCards()) {
            sb.append(card.toString());
        }
        String score = "\n\n\tScore:  " + this.getScore() + "\n";
        sb.append(score);
        return sb.toString();
    }
}

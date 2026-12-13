package ca.sheridancollege.game;

import ca.sheridancollege.core.BjCard;
import ca.sheridancollege.core.CardRank;
import ca.sheridancollege.core.CardSuit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HandTest {

    @Test
    void calculateScoreGood() {
        Hand hand = new Hand(new Bet(100));

        hand.addCard(new BjCard(CardSuit.HEARTS, CardRank.FIVE));
        hand.addCard(new BjCard(CardSuit.SPADES, CardRank.SIX));

        assertEquals(11, hand.getScore());
        assertFalse(hand.isBust());
    }

    @Test
    void calculateScoreBad() {
        Hand hand = new Hand(new Bet(100));

        hand.addCard(new BjCard(CardSuit.HEARTS, CardRank.TEN));
        hand.addCard(new BjCard(CardSuit.SPADES, CardRank.SIX));
        hand.addCard(new BjCard(CardSuit.CLUBS, CardRank.KING));

        assertEquals(26, hand.getScore());
        assertTrue(hand.isBust());
    }

    @Test
    void calculateScoreBoundary() {
        Hand hand = new Hand(new Bet(100));

        hand.addCard(new BjCard(CardSuit.HEARTS, CardRank.TEN));
        hand.addCard(new BjCard(CardSuit.SPADES, CardRank.SIX));
        hand.addCard(new BjCard(CardSuit.CLUBS, CardRank.FIVE));

        assertEquals(21, hand.getScore());
        assertFalse(hand.isBust());
    }

}

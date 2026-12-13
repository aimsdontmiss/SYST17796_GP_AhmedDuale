package ca.sheridancollege.game;

import ca.sheridancollege.core.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BjPlayerTest {
    @Test
    void hitGood() {
        Deck deck = CardFactory.createDeck();
        BjPlayer player = new BjPlayer("Octavian", new Bet(100), deck);
        BjCard card = new BjCard(CardSuit.HEARTS, CardRank.FIVE);

        player.hit(card);

        assertEquals(5, player.getHand().getScore());
        assertFalse(player.getHand().isBust());
    }

    @Test
    void hitBad() {
        Deck deck = CardFactory.createDeck();
        BjPlayer player = new BjPlayer("Octavian", new Bet(100), deck);

        player.hit(new BjCard(CardSuit.HEARTS, CardRank.KING));
        player.hit(new BjCard(CardSuit.SPADES, CardRank.SEVEN));
        player.hit(new BjCard(CardSuit.CLUBS, CardRank.SIX));

        assertEquals(23, player.getHand().getScore());
        assertTrue(player.getHand().isBust());
    }

    @Test
    void hitBoundary() {
        Deck deck = CardFactory.createDeck();
        BjPlayer player = new BjPlayer("Octavian", new Bet(100), deck);

        player.hit(new BjCard(CardSuit.HEARTS, CardRank.KING));
        player.hit(new BjCard(CardSuit.SPADES, CardRank.ACE));

        assertEquals(21, player.getHand().getScore());
        assertFalse(player.getHand().isBust());
    }

}
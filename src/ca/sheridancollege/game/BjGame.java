package ca.sheridancollege.game;

import ca.sheridancollege.core.CardFactory;
import ca.sheridancollege.core.Deck;
import ca.sheridancollege.project.Game;
import ca.sheridancollege.project.Player;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class BjGame extends Game {
    private BjPlayer player;
    private BjDealer dealer;
    private Deck deck = CardFactory.createDeck();
    private boolean gameOver = false;
    private boolean roundOver = false;
    private Player winner;

    public BjGame(String givenName) {
        super(givenName);

        this.player = initPlayer();
        this.dealer = new BjDealer(deck);
        super.setPlayers(new ArrayList<>(List.of(this.player, this.dealer)));

        this.player.getHand().addCard(deck.draw());
        this.player.getHand().addCard(deck.draw());

        this.dealer.getHand().addCard(deck.draw());
        this.dealer.getHand().addCard(deck.draw());
    }

    private BjPlayer initPlayer() {
        String playerName = JOptionPane.showInputDialog("Enter your name: ");

        Bet bet = new Bet(
                Double.parseDouble(
                        JOptionPane.showInputDialog("Enter your bet: ")
                )
        );

        return new BjPlayer(playerName, bet, deck);
    }

    public BjDealer getDealer() {
        return this.dealer;
    }

    public BjPlayer getPlayer() {
        return player;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver() {
        this.gameOver = true;
    }

    public boolean isRoundOver() {
        return roundOver;
    }

    public void setRoundOver() {
        this.roundOver = true;
    }

//    public void scorecheck() {
////        System.out.println(dealer.getHand());
////        System.out.println(player.getHand());
//
//        if (this.player.getHand().isBust()) {
//            this.winner = this.dealer;
//        } else if (this.dealer.getHand().isBust()) {
//            this.winner = this.player;
//        } else {
//            return;
//        }
//
//        this.setRoundOver();
//        System.out.println(
//                String.format("%s WINS!!!", this.winner)
//        );
//
//    }


    public void scoreCheck() {

        int playerScore = player.getHand().getScore();
        int dealerScore = dealer.getHand().getScore();

        dealer.getHand().toString();

        if (player.getHand().isBust()) {
            winner = dealer;
        }
        else if (dealer.getHand().isBust()) {
            winner = player;
        }
        else if (playerScore > dealerScore) {
            winner = player;
        }
        else if (dealerScore > playerScore) {
            winner = dealer;
        }
        else {
            winner = null;
        }

        setRoundOver();
    }


    @Override
    public void play() {

        player.play();

        // Check whether the player busted.
        if (player.getHand().isBust()) {
            scoreCheck();
            declareWinner();
            return;
        }

        // Player survived. Dealer now takes their turn.
        dealer.play();

        // Both turns are complete. Resolve the round.
        scoreCheck();

        declareWinner();
    }

    @Override
    public void declareWinner() {

        if (winner == null) {
            System.out.println("PUSH! It's a tie.");
        }
        else {
            System.out.printf("%s WINS!!!%n", winner);
        }

    }
}

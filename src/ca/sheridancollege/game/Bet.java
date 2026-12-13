package ca.sheridancollege.game;

public record Bet(double amount) {

    public Bet(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public Bet doubleDown() {
        return new Bet(amount * 2);
    }

    public Bet split() {
        return new Bet(amount / 2);
    }

    @Override
    public String toString() {
        return String.format("$%.2f", amount);
    }
}

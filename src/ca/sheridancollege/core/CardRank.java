package ca.sheridancollege.core;

public enum CardRank {

    ACE(1, 11),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9),
    TEN(10),
    JACK(10),
    QUEEN(10),
    KING(10);

    private int value;
    private int altValue;

    CardRank(int value)
    {
        this.value = value;
    }

    CardRank(int value, int altValue)
    {
        this.value = value;
        this.altValue = altValue;
    }

    public int getValue() {
        return value;
    }

    public int getAltValue() {
        return altValue;
    }

}


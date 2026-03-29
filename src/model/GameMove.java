package model;

public class GameMove {
    private final String userNumber;
    private final int cows;
    private final int bulls;

    public GameMove(String userNumber, int cows, int bulls) {
        this.userNumber = userNumber;
        this.cows = cows;
        this.bulls = bulls;
    }

    public String getUserNumber() {
        return userNumber;
    }

    public int getCows() {
        return cows;
    }

    public int getBulls() {
        return bulls;
    }

    @Override
    public String toString() {
        return userNumber + " (" + cows + " cows, " + bulls + " bulls)";
    }
}
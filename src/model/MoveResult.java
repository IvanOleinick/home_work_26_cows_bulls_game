package model;

public class MoveResult {
    private final int cows;
    private final int bulls;

    public MoveResult(int cows, int bulls) {
        this.cows = cows;
        this.bulls = bulls;
    }

    public int getCows() {
        return cows;
    }

    public int getBulls() {
        return bulls;
    }
}
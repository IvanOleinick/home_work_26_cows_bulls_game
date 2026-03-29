package service;

import model.GameMove;
import model.MoveResult;

import java.util.ArrayList;
import java.util.List;

public class BullsAndCowsGame {
    private final String secretNumber;
    private final List<GameMove> history = new ArrayList<>();
    private boolean finished;

    public BullsAndCowsGame(String secretNumber) {
        this.secretNumber = secretNumber;
        this.finished = false;
    }

    public MoveResult makeMove(String userNumber) {
        model.MoveResult result = BullsAndCowsLogic.compare(secretNumber, userNumber);

        GameMove move = new GameMove(
                userNumber,
                result.getCows(),
                result.getBulls()
        );

        history.add(move);

        if (result.getBulls() == 4) {
            finished = true;
        }

        return result;
    }

    public List<GameMove> getHistory() {
        return history;
    }

    public boolean isFinished() {
        return finished;
    }

    public int getMovesCount() {
        return history.size();
    }

    public String getSecretNumber() {
        return secretNumber;
    }
}
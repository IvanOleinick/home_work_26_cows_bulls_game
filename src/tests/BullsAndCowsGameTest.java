package tests;

import model.MoveResult;
import org.junit.jupiter.api.Test;
import service.BullsAndCowsGame;

import static org.junit.jupiter.api.Assertions.*;

public class BullsAndCowsGameTest {

    @Test
    void testGameIsNotFinishedAtStart() {
        BullsAndCowsGame game = new BullsAndCowsGame("1234");
        assertFalse(game.isFinished());
        assertEquals(0, game.getMovesCount());
    }

    @Test
    void testHistoryAfterOneMove() {
        BullsAndCowsGame game = new BullsAndCowsGame("1234");

        game.makeMove("4836");

        assertEquals(1, game.getMovesCount());
        assertEquals(1, game.getHistory().size());
    }

    @Test
    void testGameNotFinishedAfterWrongMove() {
        BullsAndCowsGame game = new BullsAndCowsGame("1234");

        game.makeMove("4321");

        assertFalse(game.isFinished());
    }

    @Test
    void testGameFinishedAfterCorrectMove() {
        BullsAndCowsGame game = new BullsAndCowsGame("1234");

        MoveResult result = game.makeMove("1234");

        assertTrue(game.isFinished());
        assertEquals(4, result.getBulls());
        assertEquals(0, result.getCows());
    }

    @Test
    void testSeveralMovesAreStoredInHistory() {
        BullsAndCowsGame game = new BullsAndCowsGame("1234");

        game.makeMove("4836");
        game.makeMove("4321");
        game.makeMove("1234");

        assertEquals(3, game.getMovesCount());
        assertEquals(3, game.getHistory().size());
    }
}
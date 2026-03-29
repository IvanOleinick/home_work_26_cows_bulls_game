package tests;

import model.MoveResult;
import org.junit.jupiter.api.Test;
import service.BullsAndCowsLogic;

import static org.junit.Assert.assertEquals;
public class BullsAndCowsLogicTest {

    @Test
    void testFullMatch() {
        MoveResult res = BullsAndCowsLogic.compare("1234", "1234");
        assertEquals(4, res.getBulls());
        assertEquals(0, res.getCows());
    }

    @Test
    void testAllCows() {
        MoveResult res = BullsAndCowsLogic.compare("1234", "4321");
        assertEquals(0, res.getBulls());
        assertEquals(4, res.getCows());
    }

    @Test
    void testMixedCase() {
        MoveResult res = BullsAndCowsLogic.compare("1234", "4836");
        assertEquals(1, res.getBulls());
        assertEquals(1, res.getCows());
    }

    @Test
    void testNoMatch() {
        MoveResult res = BullsAndCowsLogic.compare("1234", "5678");
        assertEquals(0, res.getBulls());
        assertEquals(0, res.getCows());
    }

    @Test
    void testTwoAndTwo() {
        MoveResult res = BullsAndCowsLogic.compare("1234", "1243");
        assertEquals(2, res.getBulls());
        assertEquals(2, res.getCows());
    }
}
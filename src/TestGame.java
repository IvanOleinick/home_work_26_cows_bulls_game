import model.GameMove;
import model.MoveResult;
import service.BullsAndCowsGame;

public class TestGame {
    public static void main(String[] args) {
        BullsAndCowsGame game = new BullsAndCowsGame("1234");

        MoveResult r1 = game.makeMove("4836");
        System.out.println(r1.getCows() + " cows, " + r1.getBulls() + " bulls");

        MoveResult r2 = game.makeMove("4321");
        System.out.println(r2.getCows() + " cows, " + r2.getBulls() + " bulls");

        MoveResult r3 = game.makeMove("1234");
        System.out.println(r3.getCows() + " cows, " + r3.getBulls() + " bulls");

        System.out.println("Finished: " + game.isFinished());
        System.out.println("Moves: " + game.getMovesCount());

        for (GameMove move : game.getHistory()) {
            System.out.println(move);
        }
    }
}
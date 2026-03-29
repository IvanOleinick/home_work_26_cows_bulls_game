package app;
import model.GameMove;
import model.MoveResult;
import service.BullsAndCowsGame;
import service.GameHistoryWriter;
import service.SecretNumberGenerator;

import java.util.Scanner;

public class BullsAndCowsAppl {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Bulls and Cows!");
        System.out.print("Enter your name: ");
        String playerName = scanner.nextLine();

        String secretNumber = SecretNumberGenerator.generateSecret();
        BullsAndCowsGame game = new BullsAndCowsGame(secretNumber);

        System.out.println("Hello, " + playerName + "!");
        System.out.println("Try to guess 4 different digits from 1 to 9.");

        while (!game.isFinished()) {
            System.out.print("Enter your number: ");
            String userNumber = scanner.nextLine();

            MoveResult result = game.makeMove(userNumber);

            System.out.println(result.getCows() + " cows, " + result.getBulls() + " bulls");
            System.out.println("History:");

            for (GameMove move : game.getHistory()) {
                System.out.println(move);
            }

            System.out.println();
        }

        System.out.println("Congratulations, " + playerName + "!");
        System.out.println("You guessed the number: " + game.getSecretNumber());
        System.out.println("Total moves: " + game.getMovesCount());

        GameHistoryWriter.writeHistory(playerName, game);

        scanner.close();
    }
}
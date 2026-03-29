package service;

import model.GameMove;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class GameHistoryWriter {

    public static void writeHistory(String playerName, BullsAndCowsGame game) {
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter fileTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        DateTimeFormatter textTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        File dir = new File("history");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String fileName = playerName + "_" + now.format(fileTimeFormatter) + ".txt";
        File file = new File(dir, fileName);

        try (FileWriter writer = new FileWriter(file)) {
            writer.write("Player name: " + playerName + "\n");
            writer.write("Game finished at: " + now.format(textTimeFormatter) + "\n");
            writer.write("Secret number: " + game.getSecretNumber() + "\n");
            writer.write("Total moves: " + game.getMovesCount() + "\n");
            writer.write("\n");
            writer.write("Game history:\n");

            List<GameMove> history = game.getHistory();
            for (GameMove move : history) {
                writer.write(move.toString() + "\n");
            }

            System.out.println("History saved: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error while saving history: " + e.getMessage());
        }
    }
}
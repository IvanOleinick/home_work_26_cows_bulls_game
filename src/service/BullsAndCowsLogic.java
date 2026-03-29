package service;

import model.MoveResult;

public class BullsAndCowsLogic {

    public static MoveResult compare(String secret, String guess) {
        int bulls = 0;
        int cows = 0;

        boolean[] secretUsed = new boolean[secret.length()];
        boolean[] guessUsed = new boolean[guess.length()];

        // 1. Сначала считаем bulls
        for (int i = 0; i < secret.length() && i < guess.length(); i++) {
            if (secret.charAt(i) == guess.charAt(i)) {
                bulls++;
                secretUsed[i] = true;
                guessUsed[i] = true;
            }
        }

        // 2. Потом считаем cows
        for (int i = 0; i < guess.length(); i++) {
            if (guessUsed[i]) {
                continue;
            }

            for (int j = 0; j < secret.length(); j++) {
                if (secretUsed[j]) {
                    continue;
                }

                if (guess.charAt(i) == secret.charAt(j)) {
                    cows++;
                    guessUsed[i] = true;
                    secretUsed[j] = true;
                    break;
                }
            }
        }

        return new MoveResult(cows, bulls);
    }
}
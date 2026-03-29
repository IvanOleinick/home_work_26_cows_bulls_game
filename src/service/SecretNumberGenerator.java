package service;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class SecretNumberGenerator {

    public static String generateSecret() {
        Random random = new Random();
        Set<Integer> digits = new HashSet<>();

        while (digits.size() < 4) {
            int num = random.nextInt(9) + 1;
            digits.add(num);
        }

        StringBuilder sb = new StringBuilder();

        for (int digit : digits) {
            sb.append(digit);
        }

        return sb.toString();
    }
}
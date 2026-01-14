package example;

import java.util.Random;

public class RandomNumberGenerator {
    private final Random random = new Random();

    public int getRandomNum(int bound) {
        return random.nextInt(bound);
    }
}

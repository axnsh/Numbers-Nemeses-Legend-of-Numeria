package entity;

import java.util.Random;

public class Flame {
    private int chosenNumber;
    private Random random = new Random();

    public Flame () {
        chosenNumber = random.nextInt(3) + 1; // 1-10
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
package entity;

import java.util.Random;

public class Pyromaniac2 {
    private int chosenNumber;
    private Random random = new Random();

    public Pyromaniac2 () {
        chosenNumber = random.nextInt(3) + 1; // 1-10
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
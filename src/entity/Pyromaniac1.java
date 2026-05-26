package entity;

import java.util.Random;

public class Pyromaniac1 {
    private int chosenNumber;
    private Random random = new Random();

    public Pyromaniac1 () {
        chosenNumber = random.nextInt(20) + 1; // 1-10
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
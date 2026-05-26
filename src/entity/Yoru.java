package entity;

import java.util.Random;

public class Yoru {
    private int chosenNumber;
    private Random random = new Random();

    public Yoru () {
        chosenNumber = random.nextInt(3) + 1; // 1-10
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
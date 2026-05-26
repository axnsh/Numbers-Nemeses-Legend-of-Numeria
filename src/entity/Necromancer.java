package entity;

import java.util.Random;

public class Necromancer {
    private int chosenNumber;
    private Random random = new Random();

    public Necromancer() {
        chosenNumber = random.nextInt(10) + 1; // 1-10
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
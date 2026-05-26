package entity;

import java.util.Random;

public class Blazeworm {
    private int chosenNumber;
    private Random random = new Random();

    public Blazeworm () {
        chosenNumber = random.nextInt(3) + 1; // 1-10
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
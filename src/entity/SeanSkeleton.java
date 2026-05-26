package entity;

import java.util.Random;

public class SeanSkeleton {
    private int chosenNumber;

    public SeanSkeleton() {
        chosenNumber = (int)(Math.random() * 3) + 1;
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}


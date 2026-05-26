package entity;

public class Nightborne {
    private int chosenNumber;

    public Nightborne() {
        chosenNumber = (int)(Math.random() * 3) + 1;
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}

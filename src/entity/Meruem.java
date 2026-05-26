package entity;

public class Meruem {
    private int chosenNumber;
    public Meruem() {
        chosenNumber = (int)(Math.random() * 3) + 1;
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}

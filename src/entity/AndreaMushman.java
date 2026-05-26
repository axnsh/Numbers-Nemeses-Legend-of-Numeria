package entity;

public class AndreaMushman {
    private int chosenNumber;

    public AndreaMushman() {
        chosenNumber = (int)(Math.random() * 3) + 1; // 1 to 3
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}
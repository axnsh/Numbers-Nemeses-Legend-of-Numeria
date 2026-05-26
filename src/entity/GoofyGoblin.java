package entity;

public class GoofyGoblin {
    private int chosenNumber;
    public GoofyGoblin() {
        chosenNumber = (int)(Math.random() * 3) + 1;
    }

    public int getChosenNumber() {
        return chosenNumber;
    }
}

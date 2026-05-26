package entity;

import java.util.Random;


public class AxlSoulStaff {
    private int chosenNumber;
    private Random random = new Random();

    public AxlSoulStaff() {
    	chosenNumber = random.nextInt(15) + 1;
    }
    public int getChosenNumber() {
        return chosenNumber;	
    }
}

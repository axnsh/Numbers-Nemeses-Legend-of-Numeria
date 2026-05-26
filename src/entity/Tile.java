package entity;

import java.awt.image.BufferedImage;

public class Tile {
    public BufferedImage image;  // Image of the tile
    public boolean collision = false;  // Whether player can walk on it or not

    public Tile() {
        // Default constructor
    }

    public Tile(BufferedImage image, boolean collision) {
        this.collision = collision;
    	this.image = image;

    }
}

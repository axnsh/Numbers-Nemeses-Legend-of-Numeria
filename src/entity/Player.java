package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import Main.Map;
import Main.Panel;
import Main.SpriteManager;

public class Player {
    public int worldX, worldY;
    private int size = 16;
    private int speed = 4;
    private Panel panel;
    private SpriteManager sprites;
    private Map map;

    private int animationFrame = 0;
    private int animationCounter = 0;

    public Player(Panel panel, SpriteManager sprites) {
        this.panel = panel;
        this.sprites = sprites;

        // Spawn on tile #90
        boolean found = false;
        for (int row = 0; row < panel.map.maxRow; row++) {
            for (int col = 0; col < panel.map.maxCol; col++) {
                if (panel.map.tiles[row][col] == 90) {
                    worldX = col * Panel.TILE_SIZE * Panel.SCALE;
                    worldY = row * Panel.TILE_SIZE * Panel.SCALE;
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            worldX = 0;
            worldY = 0;
        }
    }

    public void update() {
        if (panel.inDialogue) return; // freeze player during dialogue

        boolean moving = false;

        int nextX = worldX;
        int nextY = worldY;

        // Calculate tentative movement
        if (panel.up)    nextY -= speed;
        if (panel.down)  nextY += speed;
        if (panel.left)  nextX -= speed;
        if (panel.right) nextX += speed;

        // Check collision before updating world position
        int playerWidth = size * Panel.SCALE;
        int playerHeight = size * Panel.SCALE;

        if (!panel.map.isColliding(nextX, nextY, playerWidth, playerHeight)) {
            worldX = nextX;
            worldY = nextY;
            moving = (nextX != worldX || nextY != worldY);
        }

        // Clamp position
        int maxX = panel.map.maxCol * Panel.TILE_SIZE * Panel.SCALE - playerWidth;
        int maxY = panel.map.maxRow * Panel.TILE_SIZE * Panel.SCALE - playerHeight;
        worldX = Math.max(0, Math.min(worldX, maxX));
        worldY = Math.max(0, Math.min(worldY, maxY));

        // Animation
        if (moving) {
            animationCounter++;
            if (animationCounter > 10) {
                animationFrame = 1 - animationFrame;
                animationCounter = 0;
            }
        } else {
            animationFrame = 0;
        }
    }


    public void draw(Graphics2D g2) {
        int screenX = worldX - panel.cameraX;
        int screenY = worldY - panel.cameraY;

        BufferedImage img = sprites.down1; // default

        if (panel.up)    img = (animationFrame == 0) ? sprites.up1 : sprites.up2;
        if (panel.down)  img = (animationFrame == 0) ? sprites.down1 : sprites.down2;
        if (panel.left)  img = (animationFrame == 0) ? sprites.left1 : sprites.left2;
        if (panel.right) img = (animationFrame == 0) ? sprites.right1 : sprites.right2;

        g2.drawImage(img, screenX, screenY, size * Panel.SCALE, size * Panel.SCALE, null);
    }
    
    public void respawn() {
        boolean found = false;

        for (int row = 0; row < panel.map.maxRow; row++) {
            for (int col = 0; col < panel.map.maxCol; col++) {
                if (panel.map.tiles[row][col] == 90) {
                    worldX = col * Panel.TILE_SIZE * Panel.SCALE;
                    worldY = row * Panel.TILE_SIZE * Panel.SCALE;
                    found = true;
                    break;
                }
            }
            if (found) break;
        }

        if (!found) {
            worldX = 0;
            worldY = 0;
        }

        // Reset animation state
        animationFrame = 0;
        animationCounter = 0;
    }
    
    

    
    
}

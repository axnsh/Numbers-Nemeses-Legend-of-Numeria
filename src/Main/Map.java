package Main;

import Main.SpriteManager;
import java.awt.Graphics2D;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.imageio.ImageIO;
import entity.Tile;


public class Map {
	
	
    public final int maxCol = 50;
    public final int maxRow = 50;
    public final int tileSize = 16;
    public final int scale = 3;

    public int[][] tiles;
    public Tile[] tile;
    private SpriteManager sprites;

 // Necromancer animation
    private BufferedImage[] necroFrames;
    private int necroFrameIndex = 0;
    private long lastNecroFrameTime = 0;
    private final long NECRO_FRAME_DELAY = 100; // milliseconds (0.5s)
    private BufferedImage[] EvilWizFrames;
    private int EvilWizFrameIndex = 0;
    private long lastEvilWizFrameTime = 0;
    private final long EVILWIZ_FRAME_DELAY = 100; // milliseconds (0.5s)
    private BufferedImage[] FireGolemFrames;
    private int FireGolemFrameIndex = 0;
    private long lastFireGolemFrameTime = 0;
    private final long FIREGOLEM_FRAME_DELAY = 100; // milliseconds (0.5s)
 
    private BufferedImage mushroomImg;
    private BufferedImage SkeletonImg;
    private BufferedImage ElderWizardImg;
    private BufferedImage Yoru;
    private BufferedImage Paniki;
    private BufferedImage Fireworm;
    private BufferedImage Nightborne;
    private BufferedImage Goofy;
    private BufferedImage Meruem;
    private BufferedImage FireWizard;





    public boolean isColliding(int worldX, int worldY, int playerWidth, int playerHeight) {
        // Calculate the tile indices the player would occupy
        int leftCol = worldX / (tileSize * scale);
        int rightCol = (worldX + playerWidth - 1) / (tileSize * scale);
        int topRow = worldY / (tileSize * scale);
        int bottomRow = (worldY + playerHeight - 1) / (tileSize * scale);

        // Make sure indices are in bounds
        leftCol = Math.max(0, leftCol);
        rightCol = Math.min(maxCol - 1, rightCol);
        topRow = Math.max(0, topRow);
        bottomRow = Math.min(maxRow - 1, bottomRow);

        // Check each tile the player would occupy
        for (int r = topRow; r <= bottomRow; r++) {
            for (int c = leftCol; c <= rightCol; c++) {
                int tileNum = tiles[r][c];
                if (tileNum >= 0 && tileNum < tile.length && tile[tileNum] != null) {
                    if (tile[tileNum].collision) {
                        return true; // Collision detected
                    }
                }
            }
        }
        return false; // No collision
    }



    public Map(SpriteManager sprites) {
        tiles = new int[maxRow][maxCol];
        tile = new Tile[500];

        loadTileImages();
        loadMap("/map/partialmap (1).txt");

        necroFrames = new BufferedImage[] {
            sprites.boss1Necro4,
            sprites.boss1Necro3,
            sprites.boss1Necro2,
            sprites.boss1Necro1
        };
        EvilWizFrames = new BufferedImage[] {
                sprites.boss2EvilWizard1,
                sprites.boss2EvilWizard2,
                sprites.boss2EvilWizard3,
                
            };
        FireGolemFrames = new BufferedImage[] {
                sprites.FireGolem1,
                sprites.FireGolem2,
                sprites.FireGolem3,
                sprites.FireGolem4
            };
        try {
            mushroomImg = ImageIO.read(
                getClass().getResourceAsStream("/reso/Mushroom Alagad 1-1.png.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            SkeletonImg = ImageIO.read(
                getClass().getResourceAsStream("/reso/Skeleton Alagad2-1.png.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            ElderWizardImg = ImageIO.read(
                getClass().getResourceAsStream("/reso/elder wizard-1.png.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        Yoru = ImageIO.read(
                getClass().getResourceAsStream("/reso/Yoru.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        Fireworm = ImageIO.read(
                getClass().getResourceAsStream("/reso/Fireworm.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        Nightborne = ImageIO.read(
                getClass().getResourceAsStream("/reso/Alagad 1 NightBorne-1.png.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        FireWizard = ImageIO.read(
                getClass().getResourceAsStream("/reso/FireWizard.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        Meruem = ImageIO.read(
                getClass().getResourceAsStream("/reso/ALAGAD 3 GREEN SWORD-1.png.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        Goofy = ImageIO.read(
                getClass().getResourceAsStream("/reso/Goblin Alagad 2-2.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
        Paniki = ImageIO.read(
                getClass().getResourceAsStream("/reso/Bat.png")
            );
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private void loadTileImages() {
        try {
            tile[0] = new Tile(); tile[0].image = ImageIO.read(getClass().getResourceAsStream("/map/Floor 1.png"));
            tile[1] = new Tile(); tile[1].image = ImageIO.read(getClass().getResourceAsStream("/map/Brick Wall 1.png")); tile[1].collision = true;
            tile[2] = new Tile(); tile[2].image = ImageIO.read(getClass().getResourceAsStream("/map/Water 1.png")); tile[2].collision = true;
            tile[3] = new Tile(); tile[3].image = ImageIO.read(getClass().getResourceAsStream("/map/Back Face Island Edge.png")); tile[3].collision = true;
            tile[4] = new Tile(); tile[4].image = ImageIO.read(getClass().getResourceAsStream("/map/Bottom Left Island Corner.png")); tile[4].collision = true;
            tile[5] = new Tile(); tile[5].image = ImageIO.read(getClass().getResourceAsStream("/map/Front Face Island Edge.png")); tile[5].collision = true;
            tile[6] = new Tile(); tile[6].image = ImageIO.read(getClass().getResourceAsStream("/map/Top Left Island Corner.png"));
            tile[7] = new Tile(); tile[7].image = ImageIO.read(getClass().getResourceAsStream("/map/Top Right Island Corner.png"));
            tile[8] = new Tile(); tile[8].image = ImageIO.read(getClass().getResourceAsStream("/map/Grass 1.png"));
            tile[9] = new Tile(); tile[9].image = ImageIO.read(getClass().getResourceAsStream("/map/Right Island Edge.png")); tile[9].collision = true;
            tile[10] = new Tile(); tile[10].image = ImageIO.read(getClass().getResourceAsStream("/map/Left Island Edge.png")); tile[10].collision = true;
            tile[11] = new Tile(); tile[11].image = ImageIO.read(getClass().getResourceAsStream("/map/Top Right Elbow.png")); tile[11].collision = true;
            tile[12] = new Tile(); tile[12].image = ImageIO.read(getClass().getResourceAsStream("/map/Top Left Elbow.png")); tile[12].collision = true;
            tile[13] = new Tile(); tile[13].image = ImageIO.read(getClass().getResourceAsStream("/map/Bottom Right Elbow.png")); tile[13].collision = true;
            tile[14] = new Tile(); tile[14].image = ImageIO.read(getClass().getResourceAsStream("/map/Bottom Left Elbow.png")); tile[14].collision = true;
            tile[15] = new Tile(); tile[15].image = ImageIO.read(getClass().getResourceAsStream("/map/Bottom Right Island Corner.png")); tile[15].collision = true;
            tile[16] = new Tile(); tile[16].image = ImageIO.read(getClass().getResourceAsStream("/map/Brick Wall 2.png")); tile[16].collision = true;
            tile[17] = new Tile(); tile[17].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-13.png.png")); tile[17].collision = true;
            tile[18] = new Tile(); tile[18].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-14.png.png")); tile[18].collision = true;
            tile[19] = new Tile(); tile[19].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-15.png.png")); tile[19].collision = true;
            tile[20] = new Tile(); tile[20].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-16.png.png")); tile[20].collision = true;
            tile[21] = new Tile(); tile[21].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-17.png.png")); tile[21].collision = true;
            tile[22] = new Tile(); tile[22].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-18.png.png")); tile[22].collision = true;
            tile[23] = new Tile(); tile[23].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-19.png.png")); tile[23].collision = true;
            tile[24] = new Tile(); tile[24].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-20.png.png")); tile[24].collision = true;
            tile[25] = new Tile(); tile[25].image = ImageIO.read(getClass().getResourceAsStream("/map/fence set-21.png.png")); tile[25].collision = true;
            tile[26] = new Tile(); tile[26].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Corner Top Left.png")); tile[26].collision = true;
            tile[27] = new Tile(); tile[27].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Corner Top Right.png")); tile[27].collision = true;
            tile[28] = new Tile(); tile[28].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Corner Bottom Left.png")); tile[28].collision = true;
            tile[29] = new Tile(); tile[29].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Corner Outer BotLeft.png")); tile[29].collision = true;
            tile[30] = new Tile(); tile[30].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Left Wall.png")); tile[30].collision = true;
            tile[31] = new Tile(); tile[31].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Right Wall.png")); tile[31].collision = true;
            tile[32] = new Tile(); tile[32].image = ImageIO.read(getClass().getResourceAsStream("/map/Bridge Corner Inner BotLeft.png")); tile[32].collision = true;
            tile[33] = new Tile(); tile[33].image = ImageIO.read(getClass().getResourceAsStream("/map/Stairs 1.png"));
            tile[34] = new Tile(); tile[34].image = ImageIO.read(getClass().getResourceAsStream("/map/Door 1.png"));
            tile[35] = new Tile(); tile[35].image = ImageIO.read(getClass().getResourceAsStream("/map/Door 2.png"));
            tile[36] = new Tile(); tile[36].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[84] = new Tile(); tile[36].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[37] = new Tile(); tile[37].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Inner Wall.png")); tile[37].collision = true;
            tile[38] = new Tile(); tile[38].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Outer Wall.png")); tile[38].collision = true;
            tile[39] = new Tile(); tile[39].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon BotRight Corner.png")); tile[39].collision = true;
            tile[40] = new Tile(); tile[40].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon TopRight Corner.png")); tile[40].collision = true;
            tile[41] = new Tile(); tile[41].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Right Wall.png")); tile[41].collision = true;
            tile[42] = new Tile(); tile[42].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon BotLeft Corner.png")); tile[42].collision = true;
            tile[43] = new Tile(); tile[43].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon TopLeft Corner.png")); tile[43].collision = true;
            tile[44] = new Tile(); tile[44].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Left Wall.png")); tile[44].collision = true;
            tile[45] = new Tile(); tile[45].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Door Bottom.png"));
            tile[51] = new Tile(); tile[51].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Door Bottom.png"));tile[51].collision = true;
            tile[53] = new Tile(); tile[53].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Door Bottom.png"));tile[53].collision = true;
            tile[54] = new Tile(); tile[54].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Door Top.png"));tile[54 	].collision=true;
            tile[52] = new Tile(); tile[52].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Door Top.png"));tile[52].collision=true;
            tile[46] = new Tile(); tile[46].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Door Top.png"));
            tile[77] = new Tile(); tile[77].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[79] = new Tile(); tile[77].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));

            tile[76] = new Tile(); tile[76].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[100] = new Tile(); tile[100].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[101] = new Tile(); tile[101].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[60] = new Tile(); tile[60].image = ImageIO.read(getClass().getResourceAsStream("/map/Floor 1.png"));
            tile[59] = new Tile(); tile[59].image = ImageIO.read(getClass().getResourceAsStream("/map/Floor 1.png"));


            tile[90] = new Tile(); tile[90].image = ImageIO.read(getClass().getResourceAsStream("/map/Grass 1.png"));

            tile[56] = new Tile(); 
            tile[56].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));

           
            tile[57] = new Tile();
            tile[57].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[58] = new Tile();
            tile[58].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[84] = new Tile(); tile[84].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[88] = new Tile(); tile[88].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[81] = new Tile(); tile[81].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[83] = new Tile(); tile[83].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[71] = new Tile(); tile[71].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[72] = new Tile(); tile[72].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[79] = new Tile(); tile[79].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[73] = new Tile(); tile[73].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));
            tile[75] = new Tile(); tile[75].image = ImageIO.read(getClass().getResourceAsStream("/map/Dungeon Floor.png"));


            




            

            // White tile #90
            tile[90] = new Tile(); tile[90].image = ImageIO.read(getClass().getResourceAsStream("/map/Grass 1.png"));
            

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadMap(String path) {
        try {
            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) throw new RuntimeException("Map file not found: " + path);
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            for (int r = 0; r < maxRow; r++) {
                String line = br.readLine();
                if (line == null) break;
                String[] numbers = line.split(" ");
                for (int c = 0; c < maxCol; c++) {
                    if (c < numbers.length) tiles[r][c] = Integer.parseInt(numbers[c]);
                    else tiles[r][c] = 0;
                }
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    	
    public void update() {
        long now = System.currentTimeMillis();

        if (now - lastNecroFrameTime >= NECRO_FRAME_DELAY) {
            necroFrameIndex = (necroFrameIndex + 1) % necroFrames.length;
            lastNecroFrameTime = now;
        }
        if (now - lastEvilWizFrameTime >= EVILWIZ_FRAME_DELAY) {
            EvilWizFrameIndex = (EvilWizFrameIndex + 1) % EvilWizFrames.length;
            lastEvilWizFrameTime = now;
        }
        if (now - lastFireGolemFrameTime >= FIREGOLEM_FRAME_DELAY) {
            FireGolemFrameIndex = (FireGolemFrameIndex + 1) % FireGolemFrames.length;
            lastFireGolemFrameTime = now;
        }
        
        if (Panel.necroGate == true) {
        	tile[51].collision = false;
        	tile[52].collision = false;
        	
        }
        if (Panel.axlGate == true) {
        	tile[53].collision = false;
        	tile[54].collision = false;
        	
        }
        	
        }
    
        
    

    

    public void draw(Graphics2D g2, int cameraX, int cameraY) {
        for (int r = 0; r < maxRow; r++) {
            for (int c = 0; c < maxCol; c++) {
                int worldX = c * tileSize * scale;
                int worldY = r * tileSize * scale;
                int screenX = worldX - cameraX;
                int screenY = worldY - cameraY;

                if (screenX + tileSize * scale < 0 || screenY + tileSize * scale < 0 ||
                    screenX > Panel.SCREEN_WIDTH || screenY > Panel.SCREEN_HEIGHT)
                    continue;

                int tileNum = tiles[r][c];
                if (tileNum >= 0 && tileNum < tile.length && tile[tileNum] != null && tile[tileNum].image != null) {
                    
                	// Draw tile first
                    g2.drawImage(tile[tileNum].image, screenX, screenY, tileSize * scale, tileSize * scale, null);
                }
                
                

                // Overlay Necromancer on tile 56
                if (tileNum == 56 && necroFrames != null) {
                    int drawW = tileSize * scale * 4;
                    int drawH = tileSize * scale * 5;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        necroFrames[necroFrameIndex],
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                
                
                
                if (tileNum == 57 && EvilWizFrames != null) {
                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 3;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        EvilWizFrames[EvilWizFrameIndex],
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                    
                   
                }

                if (tileNum == 58 && FireGolemFrames != null) {
                    int drawW = tileSize * 5 * 5;
                    int drawH = tileSize * 5 * 5;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        FireGolemFrames[FireGolemFrameIndex],
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                    
                   
                }
                
                if (tileNum == 76 && mushroomImg != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        mushroomImg,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                if (tileNum == 77 && SkeletonImg != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        SkeletonImg,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                if (tileNum == 59 && ElderWizardImg != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        ElderWizardImg,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                if (tileNum == 81 && Goofy != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        Goofy,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                if (tileNum == 88 && Nightborne != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        Nightborne,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
 
                
                if (tileNum == 83 && Meruem != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        Meruem,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                if (tileNum == 72 && Paniki != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        Paniki,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                if (tileNum == 71 && Fireworm != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        Fireworm,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                
                if (tileNum == 75 && FireWizard != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        FireWizard,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }
                if (tileNum == 73 && Yoru != null) {

                    int drawW = tileSize * scale * 2;
                    int drawH = tileSize * scale * 2;

                    int offsetX = screenX - (drawW - tileSize * scale) / 2;
                    int offsetY = screenY - (drawH - tileSize * scale);

                    g2.drawImage(
                        Yoru,
                        offsetX,
                        offsetY,
                        drawW,
                        drawH,
                        null
                    );
                }

                
            }
        }
        
        
    }
}

package Main;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class SpriteManager {
    public BufferedImage down1, down2, up1, up2, left1, left2, right1, right2;
    BufferedImage[] boss1Necro;
    BufferedImage[] boss2EvilWiz;
    BufferedImage[] boss3FireGolem;
    BufferedImage[] Fboss3FireGolem;
    BufferedImage[] ElderWizard;
    BufferedImage[] YoruS;
    BufferedImage[] FireWorms;
    BufferedImage[] Goofys;
    BufferedImage[] Night;
    BufferedImage[] Paniki;
    BufferedImage[] Meruem;
    BufferedImage[] Flamethrow;
    


    public BufferedImage boss1Necro1,boss1Necro2,boss1Necro3,boss1Necro4;
    public BufferedImage playerRight;
    public BufferedImage goblinDialogue;
    public BufferedImage nightborne;
    public BufferedImage boss2EvilWizard1,boss2EvilWizard2,boss2EvilWizard3;
    public BufferedImage greenGoblin;
    public BufferedImage goblin;
    public BufferedImage elderWizard;
    public BufferedImage Bat,FireWizard,Yoru,Fireworm;
    public BufferedImage FireGolem1,FireGolem2,FireGolem3,FireGolem4;
    public BufferedImage FFireGolem1,FFireGolem2,FFireGolem3,FFireGolem4;

    public BufferedImage Skeleton,Mushroom;
    

    // ===== Health Bar =====
    public BufferedImage[] healthBar = new BufferedImage[11]; // 0 to 10 HP

    public void loadSprites() {
        try {
            // Player
            down1 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Down 1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Down 2.png"));
            up1 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Up 1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Up 2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Left 1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Left 2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Right 1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/reso/MC1 Right 2.png"));

            // For Panel dialogue
            playerRight = left1;
            FireGolem1 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-1.png.png"));
            FireGolem2 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-2.png.png"));
            FireGolem3 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-3.png.png"));
            FireGolem4 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-4.png.png"));
            
            
            FFireGolem1 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-1.png.png"));
            FFireGolem2 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-2.png.png"));
            FFireGolem3 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-3.png.png"));
            FFireGolem4 = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-4.png.png"));

            Bat = ImageIO.read(getClass().getResourceAsStream("/reso/Bat.png"));
            Fireworm = ImageIO.read(getClass().getResourceAsStream("/reso/Fireworm.png"));
            FireWizard = ImageIO.read(getClass().getResourceAsStream("/reso/FireWizard.png"));
            Yoru = ImageIO.read(getClass().getResourceAsStream("/reso/Yoru.png"));

            boss1Necro1= ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-3.png.png"));
            boss1Necro2 = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-2.png.png"));
            boss1Necro3 = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-1.png.png"));
            boss1Necro4 = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-4.png.png"));

            Mushroom = ImageIO.read(getClass().getResourceAsStream("/reso/Mushroom Alagad 1-1.png.png"));
            Skeleton = ImageIO.read(getClass().getResourceAsStream("/reso/Skeleton Alagad2-1.png.png"));

            boss2EvilWizard1 = ImageIO.read(getClass().getResourceAsStream("/reso/Evil Wizard-1.png (1).png"));
            boss2EvilWizard2 = ImageIO.read(getClass().getResourceAsStream("/reso/Evil Wizard-2.png (1).png"));
            boss2EvilWizard3 = ImageIO.read(getClass().getResourceAsStream("/reso/Evil Wizard-3.png (1).png"));

            greenGoblin = ImageIO.read(getClass().getResourceAsStream("/reso/ALAGAD 3 GREEN SWORD-1.png.png"));
            goblinDialogue = ImageIO.read(getClass().getResourceAsStream("/reso/Goblin Alagad 2-2.png"));
            goblin = ImageIO.read(getClass().getResourceAsStream("/reso/Goblin Alagad 2-1.png.png"));
            nightborne= ImageIO.read(getClass().getResourceAsStream("/reso/Alagad 1 Nightborne-1.png.png"));
            elderWizard= ImageIO.read(getClass().getResourceAsStream("/reso/elder wizard-1.png.png"));

            boss1Necro = new BufferedImage[4];
            boss1Necro[0] = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-1.png.png"));
            boss1Necro[1] = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-2.png.png"));
            boss1Necro[2] = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-3.png.png"));
            boss1Necro[3] = ImageIO.read(getClass().getResourceAsStream("/reso/Boss 1 Necromancer-4.png.png"));

            boss2EvilWiz = new BufferedImage[3];
            boss2EvilWiz[0] = ImageIO.read(getClass().getResourceAsStream("/reso/Evil Wizard-1.png (1).png"));
            boss2EvilWiz[1] = ImageIO.read(getClass().getResourceAsStream("/reso/Evil Wizard-2.png (1).png"));
            boss2EvilWiz[2] = ImageIO.read(getClass().getResourceAsStream("/reso/Evil Wizard-3.png (1).png"));
            //FINAL BOSS BASE FORM
            boss3FireGolem = new BufferedImage[4];
            boss3FireGolem[0] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-1.png.png"));
            boss3FireGolem[1] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-2.png.png"));
            boss3FireGolem[2] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-3.png.png"));
            boss3FireGolem[3] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS BASE FORM-4.png.png"));
            //FINAL BOSS FINAL FORM
            Fboss3FireGolem = new BufferedImage[4];
            Fboss3FireGolem[0] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-1.png.png"));
            Fboss3FireGolem[1] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-1.png.png"));
            Fboss3FireGolem[2] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-1.png.png"));
            Fboss3FireGolem[3] = ImageIO.read(getClass().getResourceAsStream("/reso/FINAL BOSS FINAL FORM-1.png.png"));
           
            ElderWizard = new BufferedImage[1];
            ElderWizard [0] = ImageIO.read(getClass().getResourceAsStream("/reso/elder wizard-1.png.png"));
            
            YoruS = new BufferedImage[1];
            YoruS [0] = ImageIO.read(getClass().getResourceAsStream("/reso/Yoru.png"));

            FireWorms = new BufferedImage[1];
            FireWorms [0] = ImageIO.read(getClass().getResourceAsStream("/reso/Fireworm.png"));

            Goofys = new BufferedImage[1];
            Goofys [0] = ImageIO.read(getClass().getResourceAsStream("/reso/Goblin Alagad 2-1.png.png"));

            Night = new BufferedImage[1];
            Night [0] = ImageIO.read(getClass().getResourceAsStream("/reso/Alagad 1 Nightborne-1.png.png"));

            Paniki = new BufferedImage[1];
            Paniki [0] = ImageIO.read(getClass().getResourceAsStream("/reso/elder wizard-1.png.png"));

            Meruem = new BufferedImage[1];
            Meruem [0] = ImageIO.read(getClass().getResourceAsStream("/reso/Bat.png"));

            Flamethrow = new BufferedImage[1];
            Flamethrow [0] = ImageIO.read(getClass().getResourceAsStream("/reso/FireWizard.png"));





         // in loadSprites()
         for (int i = 0; i <= 10; i++) {
             healthBar[i] = ImageIO.read(getClass().getResourceAsStream("/reso/HP_" + i + ".png"));
         }
        } catch (Exception e) {
            System.err.println("Error loading sprite images! Make sure they are in /reso/");
            e.printStackTrace();
        }
    }
}

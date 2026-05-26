
package Main;

import javax.imageio.ImageIO;
import javax.swing.*;

import Music.Sound;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import entity.AndreaMushman;
import entity.AxlSoulStaff;
import entity.Blazeworm;
import entity.Meruem;
import entity.Necromancer;
import entity.Nightborne;
import entity.Paniki;
import entity.Player;
import entity.Pyromaniac1;
import entity.Pyromaniac2;
import entity.SeanSkeleton;
import entity.Yoru;
import entity.Flame;


public class Panel extends JPanel implements Runnable, KeyListener, MouseListener {


    // ===== Screen settings =====
	private Sound music;
    public static final int SCREEN_COL = 16;
    public static final int SCREEN_ROW = 12;
    public static final int TILE_SIZE = 16;
    public static final int SCALE = 3;
    public static final int SCREEN_WIDTH = SCREEN_COL * TILE_SIZE * SCALE;
    public static final int SCREEN_HEIGHT = SCREEN_ROW * TILE_SIZE * SCALE;
    public boolean movementLocked = false;
    
 // ===== Screen Shake & Flash =====
    private int shake = 0;
    private int flash = 0;

    
 // ===== Death Effects =====
    private float deathFade = 0f;
    private boolean showDeathMenu = false;

    // Buttons
    private JButton yesButton;
    private JButton noButton;
    
 // ===== Pyromaniac Final Win Buttons =====
    private JButton finalYesButton;
    private JButton finalNoButton;


    private boolean showCongrats = false;
    private BufferedImage congratsImg;




    // ===== Player Name Input =====
    private boolean askingName = false;
    private String playerName = "";
    private final int MAX_NAME_LENGTH = 12;

    // ===== Game loop =====
    private Thread gameThread;
    private final int FPS = 60;

    // ===== Core objects =====
    public Player player;
    public Map map;
    public SpriteManager sprites;
    public Dialogue dialogue;

    // ===== Camera =====
    public int cameraX = 0;
    public int cameraY = 0;
    
 // ===== Pause / Resume PNG =====
    private Image pauseImg;
    private Image resumeImg;

    // clickable areas
    private Rectangle pauseRect;
    private Rectangle resumeRect;
    

    // ===== Pause & Resume Button =====
    private boolean paused = false;
    private JButton pauseButton;
    private JButton resumeButton;
    private static final int UI_BTN_W = 200;
    private static final int UI_BTN_H = 100;

    // ===== Movement flags =====
    public boolean up, down, left, right;

    // ===== Player States =====
    public boolean inDialogue = false;
    private boolean dialogueElderWizardTriggered = false;
    private boolean dialogueTriggered = false;
    private boolean dialogue2Triggered = false;
    private boolean dialogue3Triggered = false;
    private boolean dialogue5Triggered = false; 
    private boolean dialogueFlameTriggered = false;
    boolean playerInside = false;

    


    // ===== Dialogue completion flag (Tile 56 ONLY) =====
    public boolean linesFinished = false;

    // ===== Fade effect =====
    private float fadeAlpha = 0f;
    public boolean startFade = false;
    // ===== Player HP =====
    private int playerHP = 10;  // starts at 10 HP
    private boolean playerDead = false; // death flag
    private boolean hpBonusApplied = false; // bonus after finishing Necromancer
    private static final int AXL_HP_BONUS = 5;
    private static final int MAX_HP = 10;
    private boolean axlHpBonusGranted = false;



    // ===== Sean Guessing Game =====
    private boolean seanGameActive = false;
    private boolean seanGameFinished = false;
    private boolean seanGameWon = false; // NEW: track win
    private BufferedImage seanInputBox;
    private Rectangle seanInputHitbox;
    public SeanSkeleton seanSkeleton;
    private int secretNumber;
    private String playerInput = "";
    private String seanMessage = "Guess a number (1 - 3)";
    // ===== Andrea Guessing Game =====
    private boolean andreaGameActive = false;
    private boolean andreaGameFinished = false;
    private boolean andreaGameWon = false;

    private AndreaMushman andreaMushman;
    private int andreaSecretNumber;
    private String andreaInput = "";
    private String andreaMessage = "Guess a number (1 - 3)";
    
 // James Necromancer Game
    private boolean necroGameActive = false;
    private boolean necroGameFinished = false;
    private boolean necroGameWon = false;
    public static boolean necroGate = false;

    private Necromancer necromancer;  // Your Necromancer class
    private int necroSecretNumber;
    private String necroInput = "";
    private String necroMessage = "Guess a number (1 - 10)";

 // ===== Nightborne Guessing Game =====
    private boolean nightborneGameActive = false;
    private boolean nightborneGameFinished = false;
    private boolean nightborneGameWon = false;

    private Nightborne nightborne;
    private int nightborneSecretNumber;
    private String nightborneInput = "";
    private String nightborneMessage = "Guess a number (1 - 3)";
    
 // ===== Goofy Goblin Guessing Game =====
    private boolean goofyGameActive = false;
    private boolean goofyGameFinished = false;
    private boolean goofyGameWon = false;

    private Nightborne goofyGoblin; 
    private int goofySecretNumber;
    private String goofyInput = "";
    private String goofyMessage = "Guess a number (1 - 3)";
    private boolean dialogueGoofyTriggered = false; 
    
 // ===== Meruem Guessing Game =====
    private boolean meruemGameActive = false;
    private boolean meruemGameFinished = false;
    private boolean meruemGameWon = false;

    private Meruem meruem;
    private int meruemSecretNumber;
    private String meruemInput = "";
    private String meruemMessage = "Guess a number (1 - 3)";
    private boolean dialogueMeruemTriggered = false; 
    
 // ===== Axl Guessing Game =====
    private boolean axlGameActive = false;
    private boolean axlGameFinished = false;
    private boolean axlGameWon = false;
    public static boolean axlGate = false;

    private AxlSoulStaff axl;
    private int axlSecretNumber;
    private String axlInput = "";
    private String axlMessage = "Guess a number (1 - 15)";
    private boolean dialogueAxlTriggered = false;
    
    // ===== Flame Guessing Game =====
    private boolean flameGameActive = false;
    private boolean flameGameFinished = false;
    private boolean flameGameWon = false;

    private Flame flame;
    private int FlameSecretNumber;
    private String flameInput = "";
    private String flameMessage = "Guess a number (1 - 3)";
    
    // ===== Paniki Guessing Game =====
    private boolean panikiGameActive = false;
    private boolean panikiGameFinished = false;
    private boolean panikiGameWon = false;

    private Paniki paniki;
    private int panikiSecretNumber;
    private String panikiInput = "";
    private String panikiMessage = "Guess a number (1 - 3)";
    private boolean dialoguePanikiTriggered = false;

    // ===== Blazeworm Guessing Game =====
    private boolean blazewormGameActive = false;
    private boolean blazewormGameFinished = false;
    private boolean blazewormGameWon = false;

    private Blazeworm blazeworm;
    private int blazewormSecretNumber;
    private String blazewormInput = "";
    private String blazewormMessage = "Guess a number (1 - 3)";
    private boolean dialogueBlazewormTriggered = false;
    
    // ===== Yoru Guessing Game =====
    private boolean yoruGameActive = false;
    private boolean yoruGameFinished = false;
    private boolean yoruGameWon = false;

    private Yoru yoru;
    private int yoruSecretNumber;
    private String yoruInput = "";
    private String yoruMessage = "Guess a number (1 - 3)";
    private boolean dialogueYoruTriggered = false;
    
    // ===== Pyromaniac Base Form Guessing Game =====
    private boolean pyromaniac1GameActive = false;
    private boolean pyromaniac1GameFinished = false;
    private boolean pyromaniac1GameWon = false;

    private Pyromaniac1 pyromaniac1;
    private int pyromaniac1SecretNumber;
    private String pyromaniac1Input = "";
    private String pyromaniac1Message = "Guess a number (1 - 20)";
    private boolean dialoguePyromaniac1Triggered = false;

    // ===== Pyromaniac Final Form Guessing Game =====
    private boolean pyromaniac2GameActive = false;
    private boolean pyromaniac2GameFinished = false;
    private boolean pyromaniac2GameWon = false;
    private boolean pyromaniac2Attempted = false;


    private Pyromaniac2 pyromaniac2;
    private int pyromaniac2SecretNumber;
    private String pyromaniac2Input = "";
    private String pyromaniac2Message = "Guess a number (1 - 20)";
    private boolean dialoguePyromaniac2Triggered = false;


 // ===== EXIT GAME =====
    private void exitGame() {
        // Stop music safely
        if (music != null) {
            music.stop();
        }

        // Stop game thread
        if (gameThread != null && gameThread.isAlive()) {
            gameThread.interrupt();
        }

        // Close the window
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window != null) {
            window.dispose();
        }

        // Ensure JVM exits
        System.exit(0);
    }



    // ===== Start Screen =====
    private boolean startScreen = true;
    private JButton startButton;
    private Image startImage;

    // ===== Constructor =====
    public Panel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.setLayout(null);
        this.addKeyListener(this);
        this.addMouseListener(this);
        
            loadImages();

        // Load sprites
        sprites = new SpriteManager();
        sprites.loadSprites();

        // Map & Player
    
        music = new Sound();
        music.playMusic(Sound.OUTSIDE);

        

        
        map = new Map(sprites);
        player = new Player(this, sprites);
        dialogue = new Dialogue(this);

        // Load start screen PNG
        try {
            startImage = new ImageIcon(getClass().getResource("/reso/StartPage.png")).getImage();
        } catch (Exception e) {
            e.printStackTrace();
        }
        

        yesButton = new JButton(
        	    new ImageIcon(getClass().getResource("/reso/TRY.png"))
        	);

        yesButton.setBorderPainted(false);
        yesButton.setContentAreaFilled(false);
        yesButton.setFocusPainted(false);
        yesButton.setOpaque(false);

        

        yesButton.setBounds(
        	    394,  // X
        	    345,  // Y
        	    90,                     // Width (PNG width)
        	    38                       // Height (PNG height)
        	);
        
        
        noButton = new JButton(
        	    new ImageIcon(getClass().getResource("/reso/EX.png"))
        	);

        noButton.setBorderPainted(false);
        noButton.setContentAreaFilled(false);
        noButton.setFocusPainted(false);
        noButton.setOpaque(false);

        

        noButton.setBounds(
        	    284,  // X
        	    345,  // Y
        	    90,                     // Width (PNG width)
        	    38                       // Height (PNG height)
        	);



        yesButton.addActionListener(e -> restartGame());
        noButton.addActionListener(e -> exitGame());
        
        
        yesButton.setVisible(false);
        noButton.setVisible(false);


        add(yesButton);
        add(noButton);
        
        finalYesButton = new JButton(
                new ImageIcon(getClass().getResource("/reso/TRY.png"))
        );
        finalYesButton.setBorderPainted(false);
        finalYesButton.setContentAreaFilled(false);
        finalYesButton.setFocusPainted(false);
        finalYesButton.setOpaque(false);
        finalYesButton.setBounds(394, 345, 90, 38);
        finalYesButton.setVisible(false);
        finalYesButton.addActionListener(e -> restartGame());

        finalNoButton = new JButton(
                new ImageIcon(getClass().getResource("/reso/EX.png"))
        );
        finalNoButton.setBorderPainted(false);
        finalNoButton.setContentAreaFilled(false);
        finalNoButton.setFocusPainted(false);
        finalNoButton.setOpaque(false);
        finalNoButton.setBounds(284, 345, 90, 38);
        finalNoButton.setVisible(false);
        finalNoButton.addActionListener(e -> exitGame());

        add(finalYesButton);
        add(finalNoButton);



        // ===== Start Button =====
        startButton = new JButton(new ImageIcon(getClass().getResource("/reso/StartButton (5).png")));
        startButton.setBounds(SCREEN_WIDTH / 2 - 80, SCREEN_HEIGHT - 150, 150, 80);
        startButton.setBorderPainted(false);
        startButton.setContentAreaFilled(false);
        startButton.setFocusPainted(false);
        startButton.addActionListener(e -> {
            startScreen = false;
            startButton.setVisible(false);
            askingName = true;
            requestFocusInWindow();
        });
        this.add(startButton);

        // ===== Pause Button =====
        pauseButton = new JButton(new ImageIcon(getClass().getResource("/reso/PauseButton.png")));
        pauseButton.setBounds(SCREEN_WIDTH - UI_BTN_W - 20, 20, UI_BTN_W, UI_BTN_H);
        pauseButton.setBorderPainted(false);
        pauseButton.setContentAreaFilled(false);
        pauseButton.setFocusPainted(false);
        pauseButton.addActionListener(e -> setPaused(true));
       
        this.add(pauseButton);

        // ===== Resume Button =====
        resumeButton = new JButton(new ImageIcon(getClass().getResource("/reso/ResumeButton.png")));
        resumeButton.setBounds((SCREEN_WIDTH - UI_BTN_W) / 2, (SCREEN_HEIGHT - UI_BTN_H) / 2, UI_BTN_W, UI_BTN_H);
        resumeButton.setBorderPainted(false);
        resumeButton.setContentAreaFilled(false);
        resumeButton.setFocusPainted(false);
        resumeButton.setVisible(false);
        resumeButton.addActionListener(e -> setPaused(false));

        this.add(resumeButton);
        
        yesButton = new JButton(
        	    new ImageIcon(getClass().getResource("/reso/TRY.png"))
        	);
        
        yesButton.setBorderPainted(false);
        yesButton.setContentAreaFilled(false);
        yesButton.setFocusPainted(false);
        yesButton.setOpaque(false);

        

        yesButton.setBounds(
        	    394,  // X
        	    345,  // Y
        	    90,                     // Width (PNG width)
        	    38                       // Height (PNG height)
        	);
        
        
        
        noButton = new JButton(
        	    new ImageIcon(getClass().getResource("/reso/EX.png"))
        	);

        
        noButton = new JButton(
        	    new ImageIcon(getClass().getResource("/reso/EX.png"))
        	);

        noButton.setBorderPainted(false);
        noButton.setContentAreaFilled(false);
        noButton.setFocusPainted(false);
        noButton.setOpaque(false);

        

        noButton.setBounds(
        	    284,  // X
        	    345,  // Y
        	    90,                     // Width (PNG width)
        	    38                       // Height (PNG height)
        	);

        yesButton.addActionListener(e -> restartGame());
        noButton.addActionListener(e -> System.exit(0));

        this.add(yesButton);
        this.add(noButton);


        // Bring buttons to front
        this.setComponentZOrder(startButton, 0);
        this.setComponentZOrder(resumeButton, 0);
        this.setComponentZOrder(pauseButton, 0);

        // ===== Start Game Thread =====
        gameThread = new Thread(this);
        gameThread.start();
        
        
        try {
            pauseImg = new ImageIcon(getClass().getResource("/reso/PauseButton.png")).getImage();
            resumeImg = new ImageIcon(getClass().getResource("/reso/ResumeButton.png")).getImage();
        } catch (Exception e) {
            e.printStackTrace();
        }

        // define clickable areas
        pauseRect = new Rectangle(
                SCREEN_WIDTH - UI_BTN_W - 20,
                20,
                UI_BTN_W,
                UI_BTN_H
        );

        resumeRect = new Rectangle(
                (SCREEN_WIDTH - UI_BTN_W) / 2,
                (SCREEN_HEIGHT - UI_BTN_H) / 2,
                UI_BTN_W,
                UI_BTN_H
        );
        
        
        

    }
    
 
    private void loadImages() {
    	try {


                // ✅ ADD THIS
                congratsImg = ImageIO.read(
                    getClass().getResource("/reso/congrats.png")
                );

    	} catch (IOException e) {
            e.printStackTrace();
    	}
    	
    }


    





    // ===== Game Loop =====
    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double nextDrawTime = System.nanoTime() + drawInterval;

        while (true) {
            update();
            repaint();

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime /= 1000000;
                if (remainingTime < 0) remainingTime = 0;
                Thread.sleep((long) remainingTime);
                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // ===== Update =====
    public void update() {
    	

        if (paused) return;
        
        checkPyromaniac2Win();


     // 🔒 Death buttons ONLY appear on death menu
        if (!showDeathMenu) {
            yesButton.setVisible(false);
            noButton.setVisible(false);
        }

        
    	if (playerDead) {
    	    deathFade = Math.min(deathFade + 0.02f, 1f);

    	    if (deathFade >= 1f && !showDeathMenu) {
    	        showDeathMenu = true;
    	        yesButton.setVisible(true);
    	        noButton.setVisible(true);
    	    }
    	    return; // 🔒 freeze game
    	}
    	
    	
    	if (!pyromaniac2GameWon) {
    	    finalYesButton.setVisible(false);
    	    finalNoButton.setVisible(false);
    	}

    	if (pyromaniac2GameWon) {
    	    movementLocked = true;
    	}



    	
    	
        if (startScreen || askingName) return;
        movementLocked =
        	       inDialogue
        	    || seanGameActive
        	    || andreaGameActive
        	    || necroGameActive
        	    || nightborneGameActive
        	    || goofyGameActive
        	    || meruemGameActive
        	    || axlGameActive
        	    || flameGameActive
        	    || panikiGameActive
        	    || yoruGameActive
        	    || pyromaniac1GameActive 
        	    || pyromaniac2GameActive
        	    || paused
        	    || startFade;




        
        
        if (!movementLocked) {
            player.update();
            map.update();
        }


        // Camera follow
        cameraX = Math.max(0, Math.min(player.worldX - SCREEN_WIDTH / 2, map.maxCol * TILE_SIZE * SCALE - SCREEN_WIDTH));
        cameraY = Math.max(0, Math.min(player.worldY - SCREEN_HEIGHT / 2, map.maxRow * TILE_SIZE * SCALE - SCREEN_HEIGHT));

        // Tile triggers
        checkTileTriggers();
        
        
        
        if (seanGameFinished && seanGameWon
                && !dialogue3Triggered
                && !inDialogue
                && !andreaGameActive) {

            inDialogue = true;
            dialogue3Triggered = true;

            ArrayList<String> andreaLines = new ArrayList<>();
            andreaLines.add("Andrea the Mushman: Oh, so you defeated my comrade Sean…");
            andreaLines.add("Andrea the Mushman: You'll have to deal with me next!");
            andreaLines.add(playerName + ": ...Bring it on!");
            andreaLines.add("Andrea the Mushman: Before we fight, let's make things interesting.");
            andreaLines.add("Andrea the Mushman: Guess a number between 1 and 3.");
            andreaLines.add("Andrea the Mushman: Choose wisely… or face the consequences!");

            dialogue.startDialogue4(andreaLines);
        }
        
     // ===== James of Boulevard dialogue trigger =====
        if (andreaGameFinished && andreaGameWon
                && !dialogue5Triggered
                && !inDialogue) {

            inDialogue = true;
            dialogue5Triggered = true;

            ArrayList<String> jamesLines = new ArrayList<>();
            jamesLines.add("James of Boulevard: So… you survived them both.");
            jamesLines.add("James of Boulevard: Sean the Skeleton, relentless even in pieces…");
            jamesLines.add("James of Boulevard: Andrea the Mushman, ever-growing, ever-falling.");
            jamesLines.add(playerName + ": They fought for you. Now it’s over.");
            jamesLines.add("James of Boulevard: Over? No.");
            jamesLines.add("James of Boulevard: They were the gate. You are the test.");
            jamesLines.add("James of Boulevard: His boulevard was built on challenges, and I am its end.");
            jamesLines.add(playerName + ": If you’re the end, then step aside.");
            jamesLines.add("James of Boulevard: Bold. I like that.");
            jamesLines.add("James of Boulevard: Many turn back after my pawns fall—realizing too late.");
            jamesLines.add("James of Boulevard: But you? You walk forward.");
            jamesLines.add(playerName + ": I didn’t come this far to stop now.");
            jamesLines.add("James of Boulevard: Then hear this, challenger.");
            jamesLines.add("James of Boulevard: Every strike you land, every step you take…");
            jamesLines.add("James of Boulevard: will be answered.");
            jamesLines.add(playerName + ": I’m ready.");
            jamesLines.add("James of Boulevard: Good.");
            jamesLines.add("James of Boulevard: Let the boulevard witness your resolve—");
            jamesLines.add("James of Boulevard: and your defeat.");

            dialogue.startDialogue5(jamesLines);
        }
        
     // ===== Nightborne finished → Goofy Goblin dialogue =====
        if (nightborneGameFinished && nightborneGameWon
                && !dialogueGoofyTriggered
                && !inDialogue) {

            inDialogue = true;
            dialogueGoofyTriggered = true;

            ArrayList<String> goofyLines = new ArrayList<>();
            goofyLines.add("Goofy Goblin: Huh? Nightborne lost?");
            goofyLines.add("Goofy Goblin: Tch… guess shadows aren’t as scary as they think.");
            goofyLines.add("Goofy Goblin: Alright, hero. Let’s see how you handle real chaos.");
            goofyLines.add("Goofy Goblin: Guess a number between 1 and 3.");
            
            dialogue.startDialogueGoofy(goofyLines);
        }
        
     // 	MERUEM DIALOGUE
        if (goofyGameFinished && goofyGameWon
                && !dialogueMeruemTriggered
                && !inDialogue) {

            inDialogue = true;
            dialogueMeruemTriggered = true;

            ArrayList<String> meruemLines = new ArrayList<>();
            meruemLines.add("Meruem: So… two have fallen.");
            meruemLines.add("Meruem: Luck and brute force will not carry you any further.");
            meruemLines.add("Meruem: I will measure your worth properly.");
            meruemLines.add("Meruem: I am Meruem.");
            meruemLines.add("Meruem: I do not underestimate my enemies.");
            meruemLines.add("Meruem: Every move you make, every choice you take… I calculate.");
            meruemLines.add("Meruem: Show me, hero.");

            dialogue.startDialogueMeruem(meruemLines);
        }
        
        if (meruemGameFinished && meruemGameWon
                && !dialogueAxlTriggered
                && !inDialogue) {

            inDialogue = true;
            dialogueAxlTriggered = true;

            ArrayList<String> axlLines = new ArrayList<>();
            axlLines.add("Axl of the Soulstaff: …Impressive.");
            axlLines.add("Axl of the Soulstaff: My Alagads were forged to crush ambition.");
            axlLines.add("Axl of the Soulstaff: And yet, you stand.");
            axlLines.add("Axl of the Soulstaff: Very well, hero.");

            dialogue.startDialogueAxl(axlLines);
        }
        
        if (flameGameFinished && flameGameWon
                && !dialoguePanikiTriggered
                && !inDialogue) {

            inDialogue = true;
            dialoguePanikiTriggered = true;

            ArrayList<String> panikiLines = new ArrayList<>();
            panikiLines.add("Paniki: Tch… brute flames failed?");
            panikiLines.add("Paniki: Let the darkness handle this.");
            panikiLines.add("Paniki: You cannot strike what you cannot see.");
            panikiLines.add("Paniki: Fear sharpens the night.");
            panikiLines.add("Paniki: Listen closely… your end is already circling.");

            dialogue.startDialoguePaniki(panikiLines);
        }
        
        if (panikiGameFinished && panikiGameWon
                && !dialogueBlazewormTriggered
                && !inDialogue) {

            inDialogue = true;
            dialogueBlazewormTriggered = true;

            ArrayList<String> blazewormLines = new ArrayList<>();
            blazewormLines.add("Blazeworm: The surface fights were amusing.");
            blazewormLines.add("Blazeworm: Now face what crawls beneath.");
            blazewormLines.add("Blazeworm: I coil within ruin.");
            blazewormLines.add("Blazeworm: I rise when all hope sinks.");
            blazewormLines.add("Blazeworm: You will break before I do.");

            dialogue.startDialogueBlazeworm(blazewormLines);
        }
        
        if (blazewormGameFinished && blazewormGameWon
                && !dialogueYoruTriggered
                && !inDialogue) {

            inDialogue = true;
            dialogueYoruTriggered = true;

            ArrayList<String> yoruLines = new ArrayList<>();
            yoruLines.add("Yoru: …Impressive.");
            yoruLines.add("Yoru: But battles end when the blade decides.");
            yoruLines.add("Yoru: No words. No mercy.");
            yoruLines.add("Yoru: Only outcome.");
            yoruLines.add("Yoru: Draw.");

            dialogue.startDialogueYoru(yoruLines);
        }
        
        if (yoruGameFinished && yoruGameWon
                && !dialoguePyromaniac1Triggered
                && !inDialogue) {

            inDialogue = true;
            dialoguePyromaniac1Triggered = true;

            ArrayList<String> pyromaniac1Lines = new ArrayList<>();
            pyromaniac1Lines.add("Pyromaniac: …So you truly stand alone now.");
            pyromaniac1Lines.add("Pyromaniac: My finest Nemeses… reduced to silence.");
            pyromaniac1Lines.add("Pyromaniac: Very well.");
            pyromaniac1Lines.add("Pyromaniac: I am Pyromaniac.");
            pyromaniac1Lines.add("Pyromaniac: Lord of All Nemeses.");
            pyromaniac1Lines.add("Pyromaniac: I do not test heroes.");
            pyromaniac1Lines.add("Pyromaniac: I end them.");
            pyromaniac1Lines.add("Pyromaniac: Every world that resisted me burned.");
            pyromaniac1Lines.add("Pyromaniac: Numeria will be no different..");
            pyromaniac1Lines.add("Pyromaniac: Your resistance only feeds the flame.");


            dialogue.startDialoguePyromaniac1(pyromaniac1Lines);
        }
        
        if (pyromaniac1GameFinished && pyromaniac1GameWon
                && !dialoguePyromaniac2Triggered
                && !inDialogue) {

            inDialogue = true;
            dialoguePyromaniac2Triggered = true;

            ArrayList<String> pyromaniac2Lines = new ArrayList<>();
            pyromaniac2Lines.add(playerName +": …I finally won.");
            pyromaniac2Lines.add(playerName +": It's over.");
            pyromaniac2Lines.add("Pyromaniac: Over?");
            pyromaniac2Lines.add("Pyromaniac: You mistake defeat for annihilation.");
            pyromaniac2Lines.add("Pyromaniac: Witness true authority.");
            pyromaniac2Lines.add("Shinra Bansho-man: I am Shinra Bansho-man.");
            pyromaniac2Lines.add("Shinra Bansho-man: The aura that governs existence.");
            pyromaniac2Lines.add("Shinra Bansho-man: Time. Space. Fate.");
            pyromaniac2Lines.add("Shinra Bansho-man: All bow.");


            dialogue.startDialoguePyromaniac2(pyromaniac2Lines);
        }
        
        
        

     // Fade update
        if (startFade) {
            if (necroGameFinished && necroGameWon) {
                fadeAlpha -= 0.01f; // black → normal
                if (fadeAlpha <= 0f) {
                    fadeAlpha = 0f;
                    startFade = false; // fade complete
                }
            } else {
                fadeAlpha += 0.01f;
                if (fadeAlpha > 1f) fadeAlpha = 1f;
            }
        }
        // Dialogue update
        if (inDialogue) {
            dialogue.update();

            if (dialogue.isFinished()) {
                inDialogue = false;

                // Sean game finished → start Sean guessing game
                if (dialogueTriggered && !dialogue2Triggered && !dialogue3Triggered) {
                    linesFinished = true;
                    seanSkeleton = new SeanSkeleton();
                    secretNumber = seanSkeleton.getChosenNumber();
                    playerInput = "";
                    seanMessage = "Guess a number (1 - 3)";
                    seanGameActive = true;

                }

                // Andrea dialogue finished → start Andrea guessing game
                if (dialogue.isLines4Active()) {
                    andreaMushman = new AndreaMushman();
                    andreaSecretNumber = andreaMushman.getChosenNumber();
                    andreaInput = "";
                    andreaMessage = "Guess a number (1 - 3)";
                    andreaGameActive = true;

                }
                
                // Start James/Necromancer guessing game
                if (dialogue.isLines5Active()) {
                    necromancer = new Necromancer();
                    necroSecretNumber = necromancer.getChosenNumber(); // random 1-10
                    necroInput = "";
                    necroMessage = "Guess a number (1 - 10)";
                    necroGameActive = true;
                    

                }
                // Start Nightborne guessing game
                if (dialogue.isLines2Active()) {

                    nightborne = new Nightborne();
                    nightborneSecretNumber = nightborne.getChosenNumber();
                    nightborneInput = "";
                    nightborneMessage = "Guess a number (1 - 3)";
                    nightborneGameActive = true;
                }
                
                // Start Goofy Goblin game
                if (dialogue.isLinesGoofyActive()) {
                    goofyGoblin = new Nightborne(); // reuse Nightborne
                    goofySecretNumber = goofyGoblin.getChosenNumber();
                    goofyInput = ""; // ✅ cleared
                    goofyMessage = "Guess a number (1 - 3)";
                    goofyGameActive = true;
                }
                // Start Meruem Game
                if (dialogue.isLinesMeruemActive()) {
                    meruem = new Meruem();
                    meruemSecretNumber = meruem.getChosenNumber();
                    meruemInput = "";
                    meruemMessage = "Guess a number (1 - 3)";
                    meruemGameActive = true;
                }
                // Start Axl SoulStaff Game
                if (dialogue.isLinesAxlActive()) {
                    axl = new AxlSoulStaff(); 
                    axlSecretNumber = axl.getChosenNumber(); 
                    axlInput = "";        
                    axlMessage = "Guess a number (1 - 15)";
                    axlGameActive = true; 
                    startFade = false;
                }
                // Start Flamethrower Game
                if (dialogue.isLines3Active()) {
                    flame = new Flame();
                    FlameSecretNumber = flame.getChosenNumber();
                    flameInput = "";
                    flameMessage = "Guess a number (1 - 3)";
                    flameGameActive = true;
                }
                
                // Start Paniki game
                if (dialogue.isLinesPanikiActive()) {
                    paniki = new Paniki(); 
                    panikiSecretNumber = paniki.getChosenNumber();
                    panikiInput = ""; // ✅ cleared
                    panikiMessage = "Guess a number (1 - 3)";
                    panikiGameActive = true;
                }
                
                // Start Blazeworm game
                if (dialogue.isLinesBlazewormActive()) {
                    blazeworm = new Blazeworm(); 
                    blazewormSecretNumber = blazeworm.getChosenNumber();
                    blazewormInput = ""; 
                    blazewormMessage = "Guess a number (1 - 3)";
                    blazewormGameActive = true;
                }
                
                // Start Yoru game
                if (dialogue.isLinesYoruActive()) {
                    yoru = new Yoru(); 
                    yoruSecretNumber = yoru.getChosenNumber();
                    yoruInput = "";
                    yoruMessage = "Guess a number (1 - 3)";
                    yoruGameActive = true;
                }
                
                // Start Pyromaniac Base game
                if (dialogue.isLinesPyromaniac1Active()) {
                    pyromaniac1 = new Pyromaniac1(); 
                    pyromaniac1SecretNumber = pyromaniac1.getChosenNumber();
                    pyromaniac1Input = ""; 
                    pyromaniac1Message = "Guess a number (1 - 20)";
                    pyromaniac1GameActive = true;
                }
                

                if (dialogue.isLinesPyromaniac2Active()) {
                    pyromaniac2 = new Pyromaniac2();
                    pyromaniac2SecretNumber = pyromaniac2.getChosenNumber();
                    pyromaniac2Input = "";
                    pyromaniac2Message = "Final Trial: Guess a number (1 - 3)";
                    pyromaniac2GameActive = true;
                    pyromaniac2Attempted = false; 
                }
                
                if (dialogue.isLinesElderWizardActive()) {
                    inDialogue = false;
                    startFade = false;
                }




                
            }
        }
    }





	// ===== Tile Trigger Logic =====
    private void checkTileTriggers() {
        int col = player.worldX / (TILE_SIZE * SCALE);
        int row = player.worldY / (TILE_SIZE * SCALE);
        if (col < 0 || col >= map.maxCol || row < 0 || row >= map.maxRow) return;
        int tile = map.tiles[row][col];
        
	        // ===== MUSIC SWITCH =====
	        if (tile == 34 || tile == 35) {
	        	playerInside = true;
	        	if (playerInside == true){
		            music.playMusic(Sound.INSIDE);
		        	}
	        	if (playerInside == false){
		            music.playMusic(Sound.OUTSIDE);
		        	}
	        }

        // ROOM 1 TRIGGERS
        if (!dialogueTriggered && (tile == 100 || tile == 101) ) {
            inDialogue = true;
            dialogueTriggered = true;
            linesFinished = false;

            startFade = true;  
            fadeAlpha = 0f;    
            ArrayList<String> lines = new ArrayList<>();
            lines.add("James of Boulevard: So… you’ve made it this far.");
            lines.add("James of Boulevard: Many have tried to guess their way to victory.");
            lines.add("James of Boulevard: But you know? many have failed..");
            lines.add("James of Boulevard: But you do not face me yet.");
            lines.add("James of Boulevard: Before you can challenge me, you must defeat my pawns.");
            lines.add(playerName + ": (cautiously) What kind of game?");
            lines.add("James of Boulevard: A guessing game, of course.");
            lines.add("James of Boulevard: You must guess my number… or face the consequences.");
            lines.add("James of Boulevard: Step forward, warriors of chance.");
            lines.add("Sean the Skeleton: Rattle… Care to test your luck?");
            lines.add("Sean the Skeleton: I’m thinking of a number between 1 and 3.");
            lines.add("Sean the Skeleton: Guess wrong… and you’ll join my bone collection!");
            dialogue.startDialogue(lines);
        }
        // ROOM 2 TRIGGERS
        if (!dialogue2Triggered &&( tile == 57 || tile == 84 )&& necroGameWon == true) {
            inDialogue = true;
            dialogue2Triggered = true;

            startFade = true;   
            fadeAlpha = 0f;     

            ArrayList<String> lines2 = new ArrayList<>();
            lines2.add("Axl the Soulstaff: So… you are the one who survived Room 1.");
            lines2.add("Axl the Soulstaff: Pathetic creatures, those Nemeses.");
            lines2.add("Axl the Soulstaff: They were never worthy of guarding this place.");
            lines2.add("Axl the Soulstaff: Do not mistake their failure for your strength, hero.");
            lines2.add("Axl the Soulstaff: This chamber is different. Stronger. Smarter. Merciless..");
            lines2.add("Axl the Soulstaff: My Alagads will test your resolve.");
            lines2.add("Axl the Soulstaff: Defeat them… and only then will you earn the right to face me.");
            lines2.add("Nightborne: The shadows whisper your name, hero.");
            lines2.add("Nightborne: They say you believe yourself chosen.");
            lines2.add("Nightborne: Let me show you what awaits those who walk too far into the dark.");

            dialogue.startDialogue2(lines2);
        }

        // ROOM 3 TRIGGERS
        if (!dialogueFlameTriggered && (tile == 58||tile == 79) && axlGameWon == true) {
            startFade = true; inDialogue = true; dialogueFlameTriggered = true;
            ArrayList<String> lines3 = new ArrayList<>();
            lines3.add("Pyromaniac: So… the hero finally arrives. How quaint. You think you can stop me?");
            lines3.add("Yoru: Don’t underestimate us. We’ve been waiting for you.");
            lines3.add("Fireworm: Hisssss… Every step you take brings you closer to your doom!");
            lines3.add("Paniki: Screeech! I’ll tear you apart before you even swing your sword!");
            lines3.add("Fire Wizard: Foolish mortal, the flames of your failure will be spectacular!");
            lines3.add(playerName + ": I didn’t come all this way to fall now. I’ll defeat all of you!");
            lines3.add("Pyromaniac: Ha! Brave words… but words won’t save you. Yoru, strike!");
            lines3.add("Yoru: At once!");
            lines3.add("Fireworm: Hissssss! Burn!");
            lines3.add("Paniki: Screeech!");
            lines3.add("FireWizard: Flames… now!");
            lines3.add(playerName + ": I won’t let you win!");
            lines3.add("Pyromaniac: Then embrace the fire… and know your end!");
            dialogue.startDialogue3(lines3);
        }
        // ELDER WIZARD TRIGGERS
        if (!dialogueElderWizardTriggered && (tile == 59 || tile == 60 )) {
            startFade = true;
            inDialogue = true;
            dialogueElderWizardTriggered = true;
            ArrayList<String> ElderWizard = new ArrayList<>();
            ElderWizard.add("Osomreh Saput: …Another traveler.");
            ElderWizard.add("Osomreh Saput: I have spoken these words for longer than memory allows.");
            ElderWizard.add("Osomreh Saput: This world is called Numeria. For millions of years,");
            ElderWizard.add("Osomreh Saput: it has known only domination.");
            ElderWizard.add("Osomreh Saput: The Nemeses rose before kingdoms.");
            ElderWizard.add("Osomreh Saput: Before history. Countless heroes answered the call.");
            ElderWizard.add("Osomreh Saput: Warriors of steel. Sages of wisdom.");
            ElderWizard.add("Osomreh Saput: None returned. Their names are etched into stone.");
            ElderWizard.add("Osomreh Saput: Their hopes… buried beneath it.");
            ElderWizard.add("Osomreh Saput: But among the ruins lies a prophecy.");
            ElderWizard.add("Osomreh Saput: One that has endured every age.");
            ElderWizard.add("Osomreh Saput: It speaks of a single warrior.");
            ElderWizard.add("Osomreh Saput: Not chosen by strength. Not blessed by fate.");
            ElderWizard.add("Osomreh Saput: But defined by resolve.");
            ElderWizard.add("Osomreh Saput: A mind sharp enough to unravel chaos.");
            ElderWizard.add("Osomreh Saput: A will unbroken by failure.");
            ElderWizard.add("Osomreh Saput: One who challenges the Nemeses on their own terms.");
            ElderWizard.add("Osomreh Saput: This warrior will either free Numeria…");
            ElderWizard.add("Osomreh Saput: …or be lost like all before.");
            ElderWizard.add("Osomreh Saput: The Nemeses do not fight with blades.");
            ElderWizard.add("Osomreh Saput: They bind themselves to numbers.");
            ElderWizard.add("Osomreh Saput: To patterns. To uncertainty.");
            ElderWizard.add("Osomreh Saput: Each enemy hides a single truth.");
            ElderWizard.add("Osomreh Saput: A number you must uncover.");
            ElderWizard.add("Osomreh Saput: When you guess, the world will answer.");
            ElderWizard.add("Osomreh Saput: If your guess is too small,  it will whisper… Higher.");
            ElderWizard.add("Osomreh Saput: If your guess is too great, it will warn… Lower.");
            ElderWizard.add("Osomreh Saput: But knowledge demands sacrifice.");
            ElderWizard.add("Osomreh Saput: Each wrong guess drains your life.");
            ElderWizard.add("Osomreh Saput: One mistake.");
            ElderWizard.add("Osomreh Saput: One life lost.");
            ElderWizard.add("Osomreh Saput: You begin with 10 life.");
            ElderWizard.add("Osomreh Saput: Clear a chamber, and balance rewards you.");
            ElderWizard.add("Osomreh Saput: Five life returns.");
            ElderWizard.add("Osomreh Saput: But heed this law.");
            ElderWizard.add("Osomreh Saput: No mortal may exceed 10 life.");
            ElderWizard.add("Osomreh Saput: Power beyond balance is stripped away.");
            ElderWizard.add("Osomreh Saput: So I ask you... as I have asked countless others.");
            ElderWizard.add("Osomreh Saput: Will you break the cycle?");
            ElderWizard.add("Osomreh Saput: Will you be the one who returns?");
            ElderWizard.add("Osomreh Saput: Will you become the prophecy made flesh...");
            ElderWizard.add("Osomreh Saput: ...or another silent echo of failure?");
            ElderWizard.add("Osomreh Saput: Step forward, warrior.");
            ElderWizard.add("Osomreh Saput: Numeria awaits your answer.");
           
            dialogue.startDialogueElderWizard(ElderWizard);
            
        }
        
    }
    


 
 // ===== Sean Guessing Game Logic =====
    private void submitSeanGuess() {
        if (playerInput.isEmpty() || playerDead) return;

        int guess;
        try {
            guess = Integer.parseInt(playerInput);
        } catch (Exception e) {
            playerInput = "";
            return;
        }

        if (guess < 1 || guess > 3) {
            playerInput = "";
            return;
        }

        if (guess != secretNumber) {
            playerHP--;  // subtract HP
            playerInput = "";

            if (playerHP <= 0) {
                playerDead = true;
                seanGameActive = false;
                System.out.println("YOU DIED");
                return;
            }

            seanMessage = (guess > secretNumber) ? "Lower" : "Higher";
            return;
        }

        seanGameActive = false;
        seanGameFinished = true;
        seanGameWon = true;
        System.out.println("SEAN GAME : WIN");
    }

    // ===== Andrea Guessing Game Logic =====
    private void submitAndreaGuess() {
        if (andreaInput.isEmpty() || playerDead) return;

        int guess;
        try {
            guess = Integer.parseInt(andreaInput);
        } catch (Exception e) {
            andreaInput = "";
            return;
        }

        if (guess < 1 || guess > 3) {
            andreaInput = "";
            return;
        }

        if (guess != andreaSecretNumber) {
            playerHP--;
            andreaInput = "";

            if (playerHP <= 0) {
                playerDead = true;
                andreaGameActive = false;
                System.out.println("YOU DIED");
                return;
            }

            andreaMessage = (guess > andreaSecretNumber) ? "Lower" : "Higher";
            return;
        }

        andreaGameActive = false;
        andreaGameFinished = true;
        andreaGameWon = true;
        System.out.println("ANDREA GAME : WIN");
    }

    
    // ===== Necromancer Guessing Game Logic =====
    private void submitNecroGuess() {
        if (necroInput.isEmpty() || playerDead) return;

        int guess;
        try {
            guess = Integer.parseInt(necroInput);
        } catch (Exception e) {
            necroInput = "";
            return;
        }

        if (guess < 1 || guess > 10) {
            necroInput = "";
            return;
        }

        if (guess != necroSecretNumber) {
            playerHP--;
            necroInput = "";
            necroMessage = (guess > necroSecretNumber) ? "Lower" : "Higher";

            if (playerHP <= 0) {
                playerDead = true;
                necroGameActive = false;
            }
            return;
        }

        necroGameActive = false;
        necroGameFinished = true;
        necroGameWon = true;
        necroGate = true;


        if (!hpBonusApplied) {
            playerHP = Math.min(playerHP + 5, 10); // CAP HP
            hpBonusApplied = true;
        }

        startFade = true;
        fadeAlpha = 1f;
    }
    
// ===== Nightborne Guessing Game Logic =====
    private void submitNightborneGuess() {
        if (nightborneInput.isEmpty() || playerDead) return;

        int guess;
        try {
            guess = Integer.parseInt(nightborneInput);
        } catch (Exception e) {
            nightborneInput = "";
            return;
        }

        if (guess < 1 || guess > 3) {
            nightborneInput = "";
            return;
        }

        if (guess != nightborneSecretNumber) {
            playerHP--;
            nightborneInput = "";

            if (playerHP <= 0) {
                playerDead = true;
                nightborneGameActive = false;
                return;
            }

            if (guess > nightborneSecretNumber) {
                nightborneMessage = "Lower!";
            } else {
                nightborneMessage = "Higher!";
            }

            return;
        }

        nightborneGameActive = false;
        nightborneGameFinished = true;
        nightborneGameWon = true;
        nightborneMessage = "Correct! You win!";
        System.out.println("NIGHTBORNE GAME : WIN");
    }
    
 // ===== Goofy Goblin Guessing Game Logic =====
    private void submitGoofyGuess() {
        if (goofyInput.isEmpty() || playerDead) return;

        int guess;
        try {
            guess = Integer.parseInt(goofyInput);
        } catch (Exception e) {
            goofyInput = "";
            return;
        }

        if (guess < 1 || guess > 3) {
            goofyInput = "";
            return;
        }

        if (guess != goofySecretNumber) {
            playerHP--;
            goofyInput = "";

            if (playerHP <= 0) {
                playerDead = true;
                goofyGameActive = false;
                return;
            }

            goofyMessage = (guess > goofySecretNumber) ? "Lower!" : "Higher!";
            return;
        }

        // Correct guess
        goofyGameActive = false;
        goofyGameFinished = true;
        goofyGameWon = true;
        goofyMessage = "Correct! You win!";
        System.out.println("GOOFY GOBLIN GAME : WIN");
    }
    
    
    private void submitMeruemGuess() {
        if (meruemInput.isEmpty() || playerDead) return;

        int guess;
        try {
            guess = Integer.parseInt(meruemInput);
        } catch (Exception e) {
            meruemInput = "";
            return;
        }

        if (guess < 1 || guess > 3) {
            meruemInput = "";
            return;
        }

        if (guess != meruemSecretNumber) {
            playerHP--;
            meruemInput = "";

            if (playerHP <= 0) {
                playerDead = true;
                meruemGameActive = false;
                return;
            }

            meruemMessage = (guess > meruemSecretNumber) ? "Lower!" : "Higher!";
            return;
        }

        // ✅ CORRECT GUESS
        meruemGameActive = false;
        meruemGameFinished = true;
        meruemGameWon = true;
        meruemMessage = "Correct! You win!";
        System.out.println("MERUEM GAME : WIN");
    }

        
        private void submitaxlGuess() {
            if (axlInput.isEmpty() || playerDead) return;

            int guess;
            try {
                guess = Integer.parseInt(axlInput);
            } catch (Exception e) {
                axlInput = "";
                return;
            }

            if (guess < 1 || guess > 15) {
                axlInput = "";
                return;
            }

            if (guess != axlSecretNumber) {
                playerHP--;
                axlInput = "";

                if (playerHP <= 0) {
                    playerDead = true;
                    axlGameActive = false;
                    return;
                }

                axlMessage = (guess > axlSecretNumber) ? "Lower!" : "Higher!";
                return;
            }

        // Correct guess
        axlGameActive = false;
        axlGameFinished = true;
        axlGameWon = true;
        axlGate = true;
        axlMessage = "Correct! You win!";
        System.out.println("AXL GAME : WIN");
        
        if (!axlHpBonusGranted) {
            playerHP += AXL_HP_BONUS;

            // 🔒 CAP HP AT 10
            if (playerHP > MAX_HP) {
                playerHP = MAX_HP;
            }

            axlHpBonusGranted = true;
        }

    }
        
        
        private void submitFlameGuess() {
            if (flameInput.isEmpty() || playerDead) return;

            int guess;
            try {
                guess = Integer.parseInt(flameInput);
            } catch (Exception e) {
                flameInput = "";
                return;
            }

            if (guess < 1 || guess > 3) {
                playerInput = "";
                return;
            }

            if (guess != FlameSecretNumber) {
                playerHP--;  
                flameInput = "";

                if (playerHP <= 0) {
                    playerDead = true;
                    flameGameActive = false;
                    System.out.println("YOU DIED");
                    return;
                }

                flameMessage = (guess > FlameSecretNumber) ? "Lower" : "Higher";
                return;
            }

            // Correct guess
            flameGameActive = false;
            flameGameFinished = true;
            flameGameWon = true;
            System.out.println("FLAMETHROWER GAME : WIN");
        }
        
        private void submitPanikiGuess() {
            if (panikiInput.isEmpty() || playerDead) return;

            int guess;
            try {
                guess = Integer.parseInt(panikiInput);
            } catch (Exception e) {
                panikiInput = "";
                return;
            }

            if (guess < 1 || guess > 3) {
                panikiInput = "";
                return;
            }

            if (guess != panikiSecretNumber) {
                playerHP--;
                panikiInput = "";

                if (playerHP <= 0) {
                    playerDead = true;
                    panikiGameActive = false;
                    return;
                }

                panikiMessage = (guess > panikiSecretNumber) ? "Lower!" : "Higher!";
                return;
            }

            // Correct guess
            panikiGameActive = false;
            panikiGameFinished = true;
            panikiGameWon = true;
            panikiMessage = "Correct! You win!";
            System.out.println("PANIKI GAME : WIN");
        }
    
        private void submitBlazewormGuess() {
            if (blazewormInput.isEmpty() || playerDead) return;

            int guess;
            try {
                guess = Integer.parseInt(blazewormInput);
            } catch (Exception e) {
                blazewormInput = "";
                return;
            }

            if (guess < 1 || guess > 3) {
                blazewormInput = "";
                return;
            }

            if (guess != blazewormSecretNumber) {
                playerHP--;
                blazewormInput = "";

                if (playerHP <= 0) {
                    playerDead = true;
                    blazewormGameActive = false;
                    return;
                }

                blazewormMessage = (guess > blazewormSecretNumber) ? "Lower!" : "Higher!";
                return;
            }

            // Correct guess
            blazewormGameActive = false;
            blazewormGameFinished = true;
            blazewormGameWon = true;
            blazewormMessage = "Correct! You win!";
            System.out.println("PANIKI GAME : WIN");
        }
        
        private void submitYoruGuess() {
            if (yoruInput.isEmpty() || playerDead) return;

            int guess;
            try {
                guess = Integer.parseInt(yoruInput);
            } catch (Exception e) {
                yoruInput = "";
                return;
            }

            if (guess < 1 || guess > 3) {
                yoruInput = "";
                return;
            }

            if (guess != yoruSecretNumber) {
                playerHP--;
                yoruInput = "";

                if (playerHP <= 0) {
                    playerDead = true;
                    yoruGameActive = false;
                    return;
                }

                yoruMessage = (guess > yoruSecretNumber) ? "Lower!" : "Higher!";
                return;
            }

            // Correct guess
            yoruGameActive = false;
            yoruGameFinished = true;
            yoruGameWon = true;
            yoruMessage = "Correct! You win!";
            System.out.println("YORU GAME : WIN");
        }
        
        private void submitPyromaniac1Guess() {
            if (pyromaniac1Input.isEmpty() || playerDead) return;

            int guess;
            try {
                guess = Integer.parseInt(pyromaniac1Input);
            } catch (Exception e) {
                pyromaniac1Input = "";
                return;
            }

            if (guess < 1 || guess > 20) {
                pyromaniac1Input = "";
                return;
            }

            if (guess != pyromaniac1SecretNumber) {
                playerHP--;
                pyromaniac1Input = "";

                if (playerHP <= 0) {
                    playerDead = true;
                    pyromaniac1GameActive = false;
                    return;
                }

                pyromaniac1Message = (guess > pyromaniac1SecretNumber) ? "Lower!" : "Higher!";
                return;
            }

            // Correct guess
            pyromaniac1GameActive = false;
            pyromaniac1GameFinished = true;
            pyromaniac1GameWon = true;
            pyromaniac1Message = "Correct! You win!";
            System.out.println("PYROMANIAC BASE FORM GAME : WIN");
        }
        
        
        private void submitPyromaniac2Guess() {
            if (pyromaniac2Input.isEmpty() || pyromaniac2Attempted) return;

            int guess;
            try {
                guess = Integer.parseInt(pyromaniac2Input);
            } catch (Exception e) {
                pyromaniac2Input = "";
                return;
            }

            if (guess < 1 || guess > 3) {
                pyromaniac2Input = "";
                return;
            }

            pyromaniac2Attempted = true; // ❗ ONE CHANCE ONLY

            if (guess != pyromaniac2SecretNumber) {
                // 💀 INSTANT DEATH
                playerDead = true;
                pyromaniac2GameActive = false;
                pyromaniac2Message = "Wrong choice… Burn.";	
                System.out.println("PYROMANIAC FINAL FORM : FAILED");
                return;
            }

            // 🏆 CORRECT GUESS — YOU WIN
            pyromaniac2GameActive = false;
            pyromaniac2GameFinished = true;
            pyromaniac2GameWon = true;
            pyromaniac2Message = "The flame bows to you.";
            System.out.println("PYROMANIAC FINAL FORM : WIN");
            finalYesButton.setVisible(true);
            finalNoButton.setVisible(true);

        }

    






    // ===== Draw =====
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        if (shake > 0) {
            g2.translate((int)(Math.random()*10 - 5), (int)(Math.random()*10 - 5));
            shake--;
        }
        
     // ===== GAME COMPLETED SCREEN =====
        if (showCongrats && congratsImg != null) {
            g.drawImage(congratsImg, 0, 0, SCREEN_WIDTH, SCREEN_HEIGHT, null);
            return;
        }



        if (playerDead) {

            // Darken screen
            g2.setColor(new Color(0, 0, 0, 200));
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            // Red fade overlay
            g2.setColor(new Color(120, 0, 0, (int)(deathFade * 200)));
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            // YOU DIED text
            g2.setFont(new Font("Serif", Font.BOLD, 64));
            g2.setColor(Color.RED);

            String text = "YOU DIED";
            FontMetrics fm = g2.getFontMetrics();
            int x = (SCREEN_WIDTH - fm.stringWidth(text)) / 2;
            int y = SCREEN_HEIGHT / 2 - 40;

            g2.drawString(text, x, y);

            // Question
            if (showDeathMenu) {
                g2.setFont(new Font("Arial", Font.PLAIN, 20));
                g2.setColor(Color.WHITE);
                g2.drawString(
                    "Do you want to play again?",
                    SCREEN_WIDTH / 2 - 130,
                    SCREEN_HEIGHT / 2 + 10
                );
            }

            return; // ❗ nothing else draws
        }



        // ===== Main Map & Player =====
        map.draw(g2, cameraX, cameraY);
        player.draw(g2);
        

        
        // ===== Start Screen =====
        if (startScreen) {
            if (startImage != null) g2.drawImage(startImage, 0, 0, SCREEN_WIDTH, SCREEN_HEIGHT, null);
            return;
        }
        
     // ===== Pause / Resume Button (PNG) =====
        if (!startScreen && !askingName && !playerDead) {
            if (!paused) {
                g2.drawImage(
                        pauseImg,
                        pauseRect.x,
                        pauseRect.y,
                        pauseRect.width,
                        pauseRect.height,
                        null
                );
            } else {
                g2.drawImage(
                        resumeImg,
                        resumeRect.x,
                        resumeRect.y,
                        resumeRect.width,
                        resumeRect.height,
                        null
                );
            }
        }

        
      


        // ===== YOU DIED Check =====
        if (playerDead) {
            g2.setFont(new Font("Arial", Font.BOLD, 60));
            g2.setColor(Color.RED);
            String txt = "YOU DIED";
            FontMetrics fm = g2.getFontMetrics();
            int w = fm.stringWidth(txt);
            g2.drawString(txt, (SCREEN_WIDTH - w) / 2, SCREEN_HEIGHT / 2);
            return; // Stop rendering anything else
        }

        // ===== Name Input =====
        if (askingName) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
            int boxW = 360, boxH = 140;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 20));
            g2.drawString("Enter your name", boxX + 90, boxY + 35);
            g2.setFont(new Font("Arial", Font.PLAIN, 22));
            g2.drawString(playerName + "_", boxX + 30, boxY + 85);
            g2.setFont(new Font("Arial", Font.PLAIN, 14));
            g2.drawString("Press ENTER to confirm", boxX + 90, boxY + 115);
            return;
        }
        
        int hpX = 20;
        int hpY = 20;
        g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);
        // Optional: Draw numeric HP next to bar
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.setColor(Color.WHITE);
        g2.drawString("HP: " + playerHP + "/10", hpX + 220, hpY + 15);
        // ===== Dialogue Rendering =====
        if (inDialogue) {
            int lineIndex = dialogue.getCurrentLineIndex();

            if (dialogue.isLinesActive()) {
                switch (lineIndex) {
                    case 0: case 1: case 2: case 3: case 4:
                    case 6: case 7: case 8:
                        g2.drawImage(sprites.boss1Necro4, 50, SCREEN_HEIGHT - 400, 300, 250, null);
                        break;
                    case 5:
                        g2.drawImage(sprites.down1, SCREEN_WIDTH - 150, SCREEN_HEIGHT - 300, 100, 150, null);
                        break;
                    case 9: case 10: case 11:
                        g2.drawImage(sprites.Skeleton, 55, SCREEN_HEIGHT - 300, 100, 150, null);
                        break;
                }
            }

            if (dialogue.isLines2Active()) {
                switch (lineIndex) {
                    case 0: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 1: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 2: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 3: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 4: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 5: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 6: g2.drawImage(sprites.boss2EvilWizard1, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 7: g2.drawImage(sprites.nightborne, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 8: g2.drawImage(sprites.nightborne, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 9: g2.drawImage(sprites.nightborne, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;


                }
            }

            if (dialogue.isLines3Active()) {
                switch (lineIndex) {
                    case 0: g2.drawImage(sprites.FireGolem1, 50, SCREEN_HEIGHT - 550, 300, 450, null); break;
                    case 1: g2.drawImage(sprites.Yoru, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 2: g2.drawImage(sprites.Fireworm, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 3: g2.drawImage(sprites.Bat, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 4: g2.drawImage(sprites.FireWizard, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 5: g2.drawImage(sprites.down1, SCREEN_WIDTH - 150, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 6: g2.drawImage(sprites.FireGolem1, 50, SCREEN_HEIGHT - 550, 300, 450, null); break;
                    case 7: g2.drawImage(sprites.Yoru, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 8: g2.drawImage(sprites.Fireworm, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 9: g2.drawImage(sprites.Bat, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 10: g2.drawImage(sprites.FireWizard, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 11: g2.drawImage(sprites.down1, SCREEN_WIDTH - 150, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 12: g2.drawImage(sprites.FireGolem1, 50, SCREEN_HEIGHT - 550, 300, 450, null); break;
                }
            }

            if (dialogue.isLines4Active()) {
                switch (lineIndex) {
                    case 0: case 1: case 3: case 4: case 5:
                        g2.drawImage(sprites.Mushroom, 50, SCREEN_HEIGHT - 300, 100, 150, null); break;
                    case 2: g2.drawImage(sprites.down1, SCREEN_WIDTH - 150, SCREEN_HEIGHT - 300, 100, 150, null); break;                        
                }
            }

            if (dialogue.isLines5Active()) {
                int idx = dialogue.getCurrentLineIndex();
                switch(idx) {
                    case 0: case 1: case 2: case 4: case 5: case 6: case 8: case 9: case 10: case 12: case 13: case 14: case 16: case 17: case 18:
                        g2.drawImage(sprites.boss1Necro4, 50, SCREEN_HEIGHT - 450, 300, 250, null); break;
                    case 3: case 7: case 11: case 15:
                        g2.drawImage(sprites.down1, SCREEN_WIDTH - 150, SCREEN_HEIGHT - 300, 100, 150, null); break;
                }
             
            }
            
            if (dialogue.isLinesGoofyActive()) {
                g2.drawImage(
                    sprites.goblin,
                    50,
                    SCREEN_HEIGHT - 300,
                    100,
                    150,
                    null
                );
            }
            if (dialogue.isLinesMeruemActive()) {
                g2.drawImage(
                    sprites.greenGoblin,
                    50,
                    SCREEN_HEIGHT - 300,
                    100,
                    150,
                    null
                );
            }

            
            if (dialogue.isLinesAxlActive()) {
                lineIndex = dialogue.getCurrentLineIndex();
                g2.drawImage(sprites.boss2EvilWizard3, 50, SCREEN_HEIGHT - 400, 250, 300, null);
            }
            if (dialogue.isLinesPanikiActive()) {
                lineIndex = dialogue.getCurrentLineIndex();
                g2.drawImage(sprites.Bat, 50, SCREEN_HEIGHT - 400, 250, 300, null);
            }
            if (dialogue.isLinesBlazewormActive()) {
                lineIndex = dialogue.getCurrentLineIndex();
                g2.drawImage(sprites.Fireworm, 50, SCREEN_HEIGHT - 400, 250, 300, null);
            }
            if (dialogue.isLinesYoruActive()) {
                lineIndex = dialogue.getCurrentLineIndex();
                g2.drawImage(sprites.Yoru, 50, SCREEN_HEIGHT - 400, 250, 300, null);
            }
            if (dialogue.isLinesPyromaniac1Active()) {
                lineIndex = dialogue.getCurrentLineIndex();
                g2.drawImage(sprites.FireGolem4, 50, SCREEN_HEIGHT - 400, 250, 300, null);
            }
            if (dialogue.isLinesPyromaniac2Active()) {
                int idx = dialogue.getCurrentLineIndex();

                if (idx == 5 && shake == 0) { shake = 15; flash = 8; } // 🔥 trigger once

                if (idx == 0 || idx == 1) {
                    g2.drawImage(sprites.down1, SCREEN_WIDTH - 150, SCREEN_HEIGHT - 300, 100, 150, null);
                }
                else if (idx >= 2 && idx <= 4) {
                    g2.drawImage(sprites.FireGolem4, 50, SCREEN_HEIGHT - 400, 250, 300, null);
                }
                else if (idx >= 5 && idx <= 8) {
                    g2.drawImage(sprites.FFireGolem4, 50, SCREEN_HEIGHT - 400, 250, 300, null);
                }
                
            }
            if (dialogue.isLinesElderWizardActive()) {
                lineIndex = dialogue.getCurrentLineIndex();
                g2.drawImage(sprites.elderWizard, 50, SCREEN_HEIGHT - 400, 250, 300, null);
            }

            
            
            dialogue.draw(g2);

        }
        


        // ===== Sean Guessing Game =====
        if (seanGameActive) {
            // Fill the screen black
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            // Optional: Draw numeric HP next to bar
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            // Draw the guessing box
            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(seanMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(playerInput + "_", boxX + 20, boxY + 75);
        }

        // ===== Andrea Guessing Game =====
        if (andreaGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
            
            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            // Optional: Draw numeric HP next to bar
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(andreaMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(andreaInput + "_", boxX + 20, boxY + 75);
        }

        // ===== Necromancer Guessing Game =====
        if (necroGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, Panel.SCREEN_WIDTH, Panel.SCREEN_HEIGHT);
            
            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            // Optional: Draw numeric HP next to bar
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            int boxW = 360, boxH = 140;
            int boxX = (Panel.SCREEN_WIDTH - boxW) / 2;
            int boxY = (Panel.SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 18));
            g2.drawString(necroMessage, boxX + 20, boxY + 40);
            g2.setFont(new Font("Arial", Font.PLAIN, 22));
            g2.drawString(necroInput + "_", boxX + 20, boxY + 90);
        }
        
     // ===== Nightborne Guessing Game =====
        if (nightborneGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;

            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);

            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(nightborneMessage, boxX + 20, boxY + 30);

            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(nightborneInput + "_", boxX + 20, boxY + 75);
        }
        
     // ===== Goofy Goblin Guessing Game =====
        if (goofyGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(goofyMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(goofyInput + "_", boxX + 20, boxY + 75);
        }
        
     // ===== Meruem Guessing Game =====
        if (meruemGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            // Draw HP
            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.setColor(Color.WHITE);
            g2.drawString("HP: " + playerHP + "/10", hpX + 220, hpY + 15);

            // Draw guessing box
            int boxW = 300;
            int boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(meruemMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(meruemInput + "_", boxX + 20, boxY + 75);
        }
        
        // ===== Meruem Guessing Game =====
        if (axlGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            // Draw HP
            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.setColor(Color.WHITE);
            g2.drawString("HP: " + playerHP + "/10", hpX + 220, hpY + 15);

            // Draw guessing box
            int boxW = 300;
            int boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(axlMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(axlInput + "_", boxX + 20, boxY + 75);
        }
        // ===== Flamethrower Guessing Game =====
        if (flameGameActive) {
            // Fill the screen black
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            // Optional: Draw numeric HP next to bar
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            // Draw the guessing box
            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(flameMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(flameInput + "_", boxX + 20, boxY + 75);
        }
        
        // ===== Paniki Guessing Game =====
        if (panikiGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(panikiMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(panikiInput + "_", boxX + 20, boxY + 75);
        }
        // ===== Blazeworm Guessing Game =====
        if (blazewormGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(blazewormMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(blazewormInput + "_", boxX + 20, boxY + 75);
        }
        // ===== Yoru Guessing Game =====
        if (yoruGameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(yoruMessage, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(yoruInput + "_", boxX + 20, boxY + 75);
        }
        
        if (pyromaniac1GameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(pyromaniac1Message, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(pyromaniac1Input + "_", boxX + 20, boxY + 75);
        }
        
        if (pyromaniac2GameActive) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);

            hpX = 20;
            hpY = 20;
            g2.drawImage(sprites.healthBar[playerHP], hpX, hpY, 250, 60, null);

            int boxW = 300, boxH = 120;
            int boxX = (SCREEN_WIDTH - boxW) / 2;
            int boxY = (SCREEN_HEIGHT - boxH) / 2;
            g2.setColor(Color.WHITE);
            g2.drawRect(boxX, boxY, boxW, boxH);
            g2.setFont(new Font("Arial", Font.BOLD, 16));
            g2.drawString(pyromaniac2Message, boxX + 20, boxY + 30);
            g2.setFont(new Font("Arial", Font.PLAIN, 20));
            g2.drawString(pyromaniac2Input + "_", boxX + 20, boxY + 75);
        }
        
        if (flash > 0) {
            g2.setColor(new Color(255, 80, 80, 120));
            g2.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
            flash--;
        }

        

        g2.dispose();
        
     // ===== FADE OVERLAY (ALWAYS LAST) =====
        if (startFade && fadeAlpha > 0f) {
            Graphics2D gFade = (Graphics2D) g2.create();
            gFade.setColor(new Color(0f, 0f, 0f, fadeAlpha));
            gFade.fillRect(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
            gFade.dispose();
        }
        }
        
    


    // ===== Input =====
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        
        if (paused) {
            if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                setPaused(false);
            }
            return;
        }
        
        
        if (playerDead) return;

        // ===== Name Input =====
        if (askingName) {
            if (code == KeyEvent.VK_BACK_SPACE && playerName.length() > 0) {
                playerName = playerName.substring(0, playerName.length() - 1);
            } else if (code == KeyEvent.VK_ENTER && !playerName.isEmpty()) {
                askingName = false;
            } else if (playerName.length() < MAX_NAME_LENGTH) {
                char c = e.getKeyChar();
                if (Character.isLetter(c) || c == ' ') playerName += c;
            }
            return;
        }

        if (startScreen) return;

        if (code == KeyEvent.VK_ESCAPE && !startScreen && !askingName) {
            paused = false;
            pauseButton.setVisible(!paused);
            resumeButton.setVisible(paused);
            return;
        }

        if (seanGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && playerInput.length() < 1) 
                playerInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && playerInput.length() > 0) 
                playerInput = playerInput.substring(0, playerInput.length() - 1);
            if (code == KeyEvent.VK_ENTER) submitSeanGuess();
            return;
        }
        
        if (andreaGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && andreaInput.length() < 1)
                andreaInput += (code - KeyEvent.VK_0);

            if (code == KeyEvent.VK_BACK_SPACE && andreaInput.length() > 0)
                andreaInput = andreaInput.substring(0, andreaInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitAndreaGuess();
            return;
        }
        
        if (necroGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && necroInput.length() < 2) 
                necroInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && necroInput.length() > 0) 
                necroInput = necroInput.substring(0, necroInput.length() - 1);
            if (code == KeyEvent.VK_ENTER) submitNecroGuess();
            return;
        }
        
        if (nightborneGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && nightborneInput.length() < 1)
                nightborneInput += (code - KeyEvent.VK_0);

            if (code == KeyEvent.VK_BACK_SPACE && nightborneInput.length() > 0)
                nightborneInput = nightborneInput.substring(0, nightborneInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitNightborneGuess();
            return;
        }
        if (goofyGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && goofyInput.length() < 1)
                goofyInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && goofyInput.length() > 0)
               goofyInput = goofyInput.substring(0, goofyInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitGoofyGuess();
            return;
        }
        
        if (meruemGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && meruemInput.length() < 1)
                meruemInput += (code - KeyEvent.VK_0);
            
            if (code == KeyEvent.VK_BACK_SPACE && meruemInput.length() > 0)
                meruemInput = meruemInput.substring(0, meruemInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitMeruemGuess();
            return;
        }
        
        if (axlGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && axlInput.length() < 2)
                axlInput += (code - KeyEvent.VK_0);
            
            if (code == KeyEvent.VK_BACK_SPACE && axlInput.length() > 0)
                axlInput = axlInput.substring(0, axlInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitaxlGuess();
            return;
        }
        
        if (flameGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && flameInput.length() < 1) 
                flameInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && flameInput.length() > 0) 
                flameInput = flameInput.substring(0, flameInput.length() - 1);
            if (code == KeyEvent.VK_ENTER) submitFlameGuess();
            return;
        }
        
        if (panikiGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && panikiInput.length() < 1)
                panikiInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && panikiInput.length() > 0)
               panikiInput = panikiInput.substring(0, panikiInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitPanikiGuess();
            return;
        }
        
        if (blazewormGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && blazewormInput.length() < 1)
            	blazewormInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && blazewormInput.length() > 0)
            	blazewormInput = blazewormInput.substring(0, blazewormInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitBlazewormGuess();
            return;
        }
        
        if (yoruGameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && yoruInput.length() < 1)
            	yoruInput += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && yoruInput.length() > 0)
            	yoruInput = yoruInput.substring(0, yoruInput.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitYoruGuess();
            return;
        }
        
        if (pyromaniac1GameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && pyromaniac1Input.length() < 2)
            	pyromaniac1Input += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && pyromaniac1Input.length() > 0)
            	pyromaniac1Input = pyromaniac1Input.substring(0, pyromaniac1Input.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitPyromaniac1Guess();
            return;
        }
        
        if (pyromaniac2GameActive) {
            if (code >= KeyEvent.VK_0 && code <= KeyEvent.VK_9 && pyromaniac2Input.length() < 1)
            	pyromaniac2Input += (code - KeyEvent.VK_0);
            if (code == KeyEvent.VK_BACK_SPACE && pyromaniac2Input.length() > 0)
            	pyromaniac2Input = pyromaniac2Input.substring(0, pyromaniac2Input.length() - 1);

            if (code == KeyEvent.VK_ENTER) submitPyromaniac2Guess();
            return;
        }


    
        if (!movementLocked) {
            if (code == KeyEvent.VK_W) up = true;
            if (code == KeyEvent.VK_S) down = true;
            if (code == KeyEvent.VK_A) left = true;
            if (code == KeyEvent.VK_D) right = true;
        }


        if (code == KeyEvent.VK_SPACE && inDialogue) dialogue.nextLine();
    }
    
	    private void checkPyromaniac2Win() {
	        if (pyromaniac2GameWon && pyromaniac2GameFinished) {
	        	if (pyromaniac2GameWon && !showCongrats) {
	        	    showCongrats = true;
	        	}
	            movementLocked = true;
                yesButton.setVisible(true);
                noButton.setVisible(true);
	        }
	    }
    
	    private void restartGame() {

	        // =========================
	        // 🔥 HARD RESET SCREENS
	        // =========================
	        showCongrats = false;
	        showDeathMenu = false;
	        playerDead = false;
	        deathFade = 0f;

	        // =========================
	        // 🔥 HIDE ALL UI BUTTONS
	        // =========================
	        if (finalYesButton != null) finalYesButton.setVisible(false);
	        if (finalNoButton != null) finalNoButton.setVisible(false);

	        if (yesButton != null) yesButton.setVisible(false);
	        if (noButton != null) noButton.setVisible(false);

	        if (resumeButton != null) resumeButton.setVisible(false);

	        // =========================
	        // 🔥 RESET GAME STATES
	        // =========================
	        paused = false;
	        movementLocked = false;
	        inDialogue = false;
	        startFade = false;
	        fadeAlpha = 0f;

	        // =========================
	        // 🔥 RESET PLAYER
	        // =========================
	        playerHP = 10;
	        axlHpBonusGranted = false;
	        hpBonusApplied = false;

	        player.respawn();
	        // =========================
	        // 🔥 RESET ALL GAMES (IMPORTANT)
	        // =========================
	        seanGameActive = false;
	        seanGameFinished = false;
	        seanGameWon = false;

	        andreaGameActive = false;
	        andreaGameFinished = false;
	        andreaGameWon = false;

	        necroGameActive = false;
	        necroGameFinished = false;
	        necroGameWon = false;
	        necroGate = false;

	        nightborneGameActive = false;
	        nightborneGameFinished = false;
	        nightborneGameWon = false;

	        goofyGameActive = false;
	        goofyGameFinished = false;
	        goofyGameWon = false;

	        meruemGameActive = false;
	        meruemGameFinished = false;
	        meruemGameWon = false;

	        axlGameActive = false;
	        axlGameFinished = false;
	        axlGameWon = false;
	        axlGate = false;

	        flameGameActive = false;
	        flameGameFinished = false;
	        flameGameWon = false;

	        panikiGameActive = false;
	        panikiGameFinished = false;
	        panikiGameWon = false;

	        blazewormGameActive = false;
	        blazewormGameFinished = false;
	        blazewormGameWon = false;

	        yoruGameActive = false;
	        yoruGameFinished = false;
	        yoruGameWon = false;

	        pyromaniac1GameActive = false;
	        pyromaniac1GameFinished = false;
	        pyromaniac1GameWon = false;

	        pyromaniac2GameActive = false;
	        pyromaniac2GameFinished = false;
	        pyromaniac2GameWon = false;
	        pyromaniac2Attempted = false;

	        // =========================
	        // 🔥 RESET DIALOGUES
	        // =========================
	        dialogueTriggered = false;
	        dialogue2Triggered = false;
	        dialogue3Triggered = false;
	        dialogue5Triggered = false;
	        dialogueFlameTriggered = false;
	        dialogueGoofyTriggered = false;
	        dialogueMeruemTriggered = false;
	        dialogueAxlTriggered = false;
	        dialoguePanikiTriggered = false;
	        dialogueBlazewormTriggered = false;
	        dialogueYoruTriggered = false;
	        dialoguePyromaniac1Triggered = false;
	        dialoguePyromaniac2Triggered = false;
	        dialogueElderWizardTriggered = false;

	        linesFinished = false;

	        // =========================
	        // 🔥 RESET CAMERA
	        // =========================
	        cameraX = 0;
	        cameraY = 0;

	        // =========================
	        // 🔥 FORCE SWING REFRESH
	        // =========================
	        revalidate();
	        repaint();
	    }

    
 // ===== GLOBAL HARD PAUSE =====
    public void setPaused(boolean value) {
        paused = value;

        if (paused) {
            music.pause();

            // Hide interactive buttons
            pauseButton.setVisible(false);
            resumeButton.setVisible(true);

            requestFocusInWindow();
        } else {
            music.resume();

            pauseButton.setVisible(true);
            resumeButton.setVisible(false);

            requestFocusInWindow();
        }
    }




    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (!movementLocked || inDialogue == true) {
            if (code == KeyEvent.VK_W) up = false;
            if (code == KeyEvent.VK_S) down = false;
            if (code == KeyEvent.VK_A) left = false;
            if (code == KeyEvent.VK_D) right = false;
        }
    }

	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mousePressed(MouseEvent e) {
	    int mx = e.getX();
	    int my = e.getY();

	    if (startScreen || askingName || playerDead) return;

	    // Pause click
	    if (!paused && pauseRect.contains(mx, my)) {
	        paused = true;
	        return;
	    }

	    if (paused) {
	        // Only resume click allowed
	        if (resumeRect.contains(e.getPoint())) {
	            setPaused(false);
	        }
	        return;
	    }
	    
	    
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}

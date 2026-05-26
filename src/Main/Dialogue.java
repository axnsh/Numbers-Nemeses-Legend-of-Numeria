package Main;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Dialogue {

    // ===== Dialogue lines for different mobs =====
    private List<String> lines;
    private List<String> lines2;
    private List<String> lines3;
    private List<String> lines4;
    private List<String> lines5;
    private List<String> linesGoofy;
    private List<String> linesMeruem;
    private List<String> linesAxl; 
    private List<String> linesFlame; 
    private List<String> linesPaniki; 
    private List<String> linesBlazeworm; 
    private List<String> linesYoru;
    private List<String> linesPyromaniac1; 
    private List<String> linesPyromaniac2; 
    private List<String> linesElderWizard; // NEW


    


    private int currentLine;
    private int charIndex;
    private boolean finished;

    // Dialogue box settings
    private final int x, y, width, height;
    private final int charSpeed = 2; // Characters per frame

    public Dialogue(Panel panel) {
        lines = new ArrayList<>();
        lines2 = new ArrayList<>();
        lines3 = new ArrayList<>();
        lines4 = new ArrayList<>();
        lines5 = new ArrayList<>();
        linesGoofy = new ArrayList<>();
        linesMeruem = new ArrayList<>();
        linesAxl = new ArrayList<>(); // NEW
        linesFlame = new ArrayList<>(); // NEW
        linesPaniki = new ArrayList<>();
        linesBlazeworm = new ArrayList<>();
        linesYoru = new ArrayList<>();
        linesPyromaniac1 = new ArrayList<>();
        linesPyromaniac2 = new ArrayList<>();
        linesElderWizard = new ArrayList<>();




        finished = true;

        width = Panel.SCREEN_WIDTH - 40;
        height = 120;
        x = 20;
        y = Panel.SCREEN_HEIGHT - height - 20;
    }
    
    

    // ===== Start dialogues =====
    public void startDialogue(List<String> textLines) { resetAll(); lines.addAll(textLines); resetCounters(); }
    public void startDialogue2(List<String> textLines) { resetAll(); lines2.addAll(textLines); resetCounters(); }
    public void startDialogue3(List<String> textLines) { resetAll(); lines3.addAll(textLines); resetCounters(); }
    public void startDialogue4(List<String> textLines) { resetAll(); lines4.addAll(textLines); resetCounters(); }
    public void startDialogue5(List<String> textLines) { resetAll(); lines5.addAll(textLines); resetCounters(); }
    public void startDialogueGoofy(List<String> textLines) { resetAll(); linesGoofy.addAll(textLines); resetCounters(); }
    public void startDialogueMeruem(List<String> textLines) { resetAll(); linesMeruem.addAll(textLines); resetCounters(); }
    public void startDialogueAxl(List<String> textLines) { resetAll(); linesAxl.addAll(textLines); resetCounters(); } // NEW
    public void startDialogueFlame(List<String> textLines) { resetAll(); linesFlame.addAll(textLines); resetCounters(); } // NEW
    public void startDialoguePaniki(List<String> textLines) { resetAll(); linesPaniki.addAll(textLines); resetCounters(); } // NEW
    public void startDialogueBlazeworm(List<String> textLines) { resetAll(); linesBlazeworm.addAll(textLines); resetCounters(); } // NEW
    public void startDialogueYoru(List<String> textLines) { resetAll(); linesYoru.addAll(textLines); resetCounters(); } // NEW
    public void startDialoguePyromaniac1(List<String> textLines) { resetAll(); linesPyromaniac1.addAll(textLines); resetCounters(); } // NEW
    public void startDialoguePyromaniac2(List<String> textLines) { resetAll(); linesPyromaniac2.addAll(textLines); resetCounters(); } // NEW
    public void startDialogueElderWizard(List<String> textLines) { resetAll(); linesElderWizard.addAll(textLines); resetCounters(); } // NEW

 // ===== Reset ALL dialogues (for full game restart) =====
    public void reset() {
        resetAll();
        currentLine = 0;
        charIndex = 0;
        finished = true;
    }

    // ===== ArrayList overloads for convenience =====
    public void startDialogue(ArrayList<String> textLines) { startDialogue((List<String>) textLines); }
    public void startDialogue2(ArrayList<String> textLines) { startDialogue2((List<String>) textLines); }
    public void startDialogue3(ArrayList<String> textLines) { startDialogue3((List<String>) textLines); }
    public void startDialogue4(ArrayList<String> textLines) { startDialogue4((List<String>) textLines); }
    public void startDialogue5(ArrayList<String> textLines) { startDialogue5((List<String>) textLines); }
    public void startDialogueGoofy(ArrayList<String> textLines) { startDialogueGoofy((List<String>) textLines); }
    public void startDialogueMeruem(ArrayList<String> textLines) { startDialogueMeruem((List<String>) textLines); }
    public void startDialogueAxl(ArrayList<String> textLines) { startDialogueAxl((List<String>) textLines); }
    public void startDialogueFlame(ArrayList<String> textLines) { startDialogueFlame((List<String>) textLines); }
    public void startDialoguePaniki(ArrayList<String> textLines) { startDialoguePaniki((List<String>) textLines); }
    public void startDialogueBlazeworm(ArrayList<String> textLines) { startDialogueBlazeworm((List<String>) textLines); }
    public void startDialogueYoru(ArrayList<String> textLines) { startDialogueYoru((List<String>) textLines); }
    public void startDialoguePyromaniac1(ArrayList<String> textLines) { startDialoguePyromaniac1((List<String>) textLines); }
    public void startDialoguePyromaniac2(ArrayList<String> textLines) { startDialoguePyromaniac2((List<String>) textLines); }
    public void startDialogueElderWizard(ArrayList<String> textLines) { startDialogueElderWizard((List<String>) textLines); }



    // Clear all lines
    private void resetAll() {
        lines.clear();
        lines2.clear();
        lines3.clear();
        lines4.clear();
        lines5.clear();
        linesGoofy.clear();
        linesMeruem.clear();
        linesAxl.clear(); // NEW
        linesFlame.clear(); // NEW
        linesPaniki.clear(); // NEW
        linesBlazeworm.clear(); // NEW
        linesYoru.clear(); // NEW
        linesPyromaniac1.clear(); // NEW
        linesPyromaniac2.clear(); // NEW
        linesElderWizard.clear(); // NEW




    }

    // Reset counters
    private void resetCounters() {
        currentLine = 0;
        charIndex = 0;
        finished = false;
    }

    // ===== Update dialogue each frame =====
    public void update() {
        if (finished) return;
        List<String> activeLines = getActiveLines();
        if (!activeLines.isEmpty()) {
            String currentText = activeLines.get(currentLine);
            if (charIndex < currentText.length()) {
                charIndex += charSpeed;
                if (charIndex > currentText.length()) charIndex = currentText.length();
            }
        }
    }

    // ===== Advance to next line =====
    public void nextLine() {
        if (finished) return;
        List<String> activeLines = getActiveLines();
        if (!activeLines.isEmpty()) {
            String currentText = activeLines.get(currentLine);
            if (charIndex < currentText.length()) {
                charIndex = currentText.length(); // fast-forward
            } else if (currentLine < activeLines.size() - 1) {
                currentLine++;
                charIndex = 0;
            } else {
                finished = true;
            }
        }
    }

    // ===== Draw dialogue box =====
    public void draw(Graphics2D g2) {
        if (finished) return;

        // Background
        g2.setColor(new Color(0, 0, 0, 200));
        g2.fillRoundRect(x, y, width, height, 15, 15);

        // Text
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 20));

        List<String> activeLines = getActiveLines();
        if (!activeLines.isEmpty()) {
            String text = activeLines.get(currentLine).substring(0, charIndex);
            g2.drawString(text, x + 20, y + 40);
        }
    }

    // ===== Get currently active lines =====
    private List<String> getActiveLines() {
        if (!linesElderWizard.isEmpty()) return linesElderWizard;       // NEW
        if (!linesPyromaniac2.isEmpty()) return linesPyromaniac2;       // NEW
        if (!linesPyromaniac1.isEmpty()) return linesPyromaniac1;       // NEW
        if (!linesYoru.isEmpty()) return linesYoru;       // NEW
        if (!linesBlazeworm.isEmpty()) return linesBlazeworm;       // NEW
        if (!linesPaniki.isEmpty()) return linesPaniki;       // NEW
        if (!linesFlame.isEmpty()) return linesFlame;       // NEW
        if (!linesFlame.isEmpty()) return linesFlame;       // NEW
        if (!linesAxl.isEmpty()) return linesAxl;       // NEW
        if (!linesMeruem.isEmpty()) return linesMeruem;
        if (!linesGoofy.isEmpty()) return linesGoofy;
        if (!lines5.isEmpty()) return lines5;
        if (!lines4.isEmpty()) return lines4;
        if (!lines3.isEmpty()) return lines3;
        if (!lines2.isEmpty()) return lines2;
        return lines;
    }

    // ===== Status getters =====
    public boolean isFinished() { return finished; }
    public int getCurrentLineIndex() { return currentLine; }

    public boolean isLinesActive() { return !lines.isEmpty(); }
    public boolean isLines2Active() { return !lines2.isEmpty(); }
    public boolean isLines3Active() { return !lines3.isEmpty(); }
    public boolean isLines4Active() { return !lines4.isEmpty(); }
    public boolean isLines5Active() { return !lines5.isEmpty(); }
    public boolean isLinesGoofyActive() { return !linesGoofy.isEmpty(); }
    public boolean isLinesMeruemActive() { return !linesMeruem.isEmpty(); }
    public boolean isLinesAxlActive() { return !linesAxl.isEmpty(); } // NEW
    public boolean isLinesFlameActive() { return !linesFlame.isEmpty(); } // NEW
    public boolean isLinesPanikiActive() { return !linesPaniki.isEmpty(); } // NEW
    public boolean isLinesBlazewormActive() { return !linesBlazeworm.isEmpty(); } // NEW
    public boolean isLinesYoruActive() { return !linesYoru.isEmpty(); } // NEW
    public boolean isLinesPyromaniac1Active() { return !linesPyromaniac1.isEmpty(); } // NEW
    public boolean isLinesPyromaniac2Active() { return !linesPyromaniac2.isEmpty(); } // NEW
    public boolean isLinesElderWizardActive() { return !linesElderWizard.isEmpty(); } // NEW


}

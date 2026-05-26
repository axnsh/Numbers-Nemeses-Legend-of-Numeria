package Music;

import javax.sound.sampled.*;
import java.net.URL;

public class Sound {

    private Clip clip;
    private String currentFile = "";

    private long pausePosition = 0; // ✅ ADD THIS

    public static final String OUTSIDE = "/Music/OUTSIDE DUNGEON SONG.wav";
    public static final String INSIDE  = "/Music/INSIDE DUNGEON SONG.wav";

    public void playMusic(String path) {

        // 🔒 Prevent restarting the same song
        if (currentFile.equals(path)) return;

        stop();

        try {
            URL url = getClass().getResource(path);
            AudioInputStream ais = AudioSystem.getAudioInputStream(url);
            clip = AudioSystem.getClip();
            clip.open(ais);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start(); // ✅ make sure it starts

            currentFile = path;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
        }
        pausePosition = 0;
        currentFile = "";
    }

    // 🔇 PAUSE MUSIC
    public void pause() {
        if (clip != null && clip.isRunning()) {
            pausePosition = clip.getMicrosecondPosition();
            clip.stop();
        }
    }

    // 🔊 RESUME MUSIC
    public void resume() {
        if (clip != null && !clip.isRunning()) {
            clip.setMicrosecondPosition(pausePosition);
            clip.start();
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package audio;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 *
 * @author a.kargin
 */
public class SoundManager {
    public static final int BOMB = 0;
    public static final int CLEAR = 1;
    public static final int EMPTYCLEAR = 2;
    public static final int FLAG = 3;
    public static final int UNFLAG = 4;
    public static final int WIN = 5;
    
    private static final String[] paths = { "/sounds/Bomb.wav",
                                            "/sounds/Clear.wav",   
                                            "/sounds/EmptyClear.wav",
                                            "/sounds/Flag.wav",
                                            "/sounds/UnFlag.wav",
                                            "/sounds/Win.wav"};
    
    private static final Clip[] clips = new Clip[6];
    
    public static void load(){
        for (int i = 0; i < clips.length; i++) {
            try {
                AudioInputStream ais = AudioSystem.getAudioInputStream(SoundManager.class.getResource(paths[i]));
                
                clips[i] = AudioSystem.getClip();
               clips[i].open(ais);
            } catch (Exception e) {
                System.out.println("Error loading sound");
            }                        
        }
    }
}

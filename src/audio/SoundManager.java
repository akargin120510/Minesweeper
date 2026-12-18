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

    private static final int SOUNDAMOUNT = 6;
    private static final int COPYAMOUNT = 5;

    private static final String[] paths = {
        "/sounds/Bomb.wav",
        "/sounds/Clear.wav",
        "/sounds/EmptyClear.wav",
        "/sounds/Flag.wav",
        "/sounds/UnFlag.wav",
        "/sounds/Win.wav"};

    private static final Clip[][] clips = new Clip[SOUNDAMOUNT][COPYAMOUNT];
    private static int copyToPlay = 0;

    public static void loadSounds() {
        for (int clip = 0; clip < clips.length; clip++) {
            for (int copy = 0; copy < COPYAMOUNT; copy++) {
                try {
                    AudioInputStream ais = AudioSystem.getAudioInputStream(SoundManager.class.getResource(paths[clip]));
                    clips[clip][copy] = AudioSystem.getClip();
                    clips[clip][copy].open(ais);
                } catch (Exception e) {
                    System.out.println("Error loading copy " + copy + " from " + paths[clip]);
                }
            }
        }
    }

    public static void play(int index) {
        clips[index][copyToPlay].stop();
        clips[index][copyToPlay].setFramePosition(0);
        clips[index][copyToPlay].start();

        copyToPlay = (copyToPlay + 1) % COPYAMOUNT;
    }
}

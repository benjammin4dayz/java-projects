package brickbreaker.audio;

import common.audio.*;

public class SoundPlayer {
    private SoundPlayer() {
    }

    public static void play(SoundFX sound) {
        TonePlayer.play(sound.tone());
    }
}
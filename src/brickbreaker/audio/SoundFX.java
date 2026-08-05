package brickbreaker.audio;

import common.audio.*;

public enum SoundFX {
    BALL_BOUNCE(new Tone(900, 50, 0.5)),
    BRICK_HIT(new Tone(450, 120, 0.8)),
    GAME_OVER(new Tone(200, 500, 1.0));

    private final Tone tone;

    SoundFX(Tone tone) {
        this.tone = tone;
    }

    public Tone tone() {
        return tone;
    }
}
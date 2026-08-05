package common.audio;

import javax.sound.sampled.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TonePlayer {
    private static final ExecutorService AUDIO = Executors.newSingleThreadExecutor();

    private TonePlayer() {
    }

    public static void play(Tone tone) {
        AUDIO.submit(() -> {
            try {
                float sampleRate = 44100f;
                int samples = (int) (sampleRate * tone.durationMs() / 1000.0);

                byte[] data = new byte[samples * 2];

                for (int i = 0; i < samples; i++) {
                    double time = i / sampleRate;

                    double wave = Math.sin(
                            2 * Math.PI * tone.frequency() * time);

                    double envelope = 1.0 - (double) i / samples;

                    short value = (short) (wave *
                            envelope *
                            tone.volume() *
                            Short.MAX_VALUE);

                    data[i * 2] = (byte) (value & 0xff);
                    data[i * 2 + 1] = (byte) ((value >> 8) & 0xff);
                }

                AudioFormat format = new AudioFormat(
                        sampleRate,
                        16,
                        1,
                        true,
                        false);

                try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
                    line.open(format);
                    line.start();

                    line.write(data, 0, data.length);

                    line.drain();
                    line.stop();
                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }
}
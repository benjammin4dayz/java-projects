package common.audio;

public record Tone(
                double frequency,
                int durationMs,
                double volume) {
}
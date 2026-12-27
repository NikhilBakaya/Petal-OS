package util;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;

/**
 * Plays a soft, layered ambient tone for focus sessions - generated in
 * real time rather than loaded from audio files, so there's nothing to
 * install or go missing. This is what makes the top bar's music button
 * always functional instead of showing "N/A": isAvailable() is always
 * true because there's no external dependency to be missing.
 *
 * Three presets (Calm / Focus / Deep) are offered so the "skip to next
 * track" button in the top bar has something real to do.
 */
public class MusicPlayer {

    private static final float SAMPLE_RATE = 44100f;
    private static final String[] PRESET_NAMES = {"Calm", "Focus", "Deep"};

    // Each preset layers two low sine tones for a soft, non-fatiguing pad
    // sound - no melody, just a steady ambient bed.
    private static final double[][] PRESET_FREQUENCIES_HZ = {
            {220.00, 329.63}, // Calm  - A3 + E4
            {196.00, 293.66}, // Focus - G3 + D4
            {110.00, 164.81}  // Deep  - A2 + E3
    };

    private int currentPresetIndex = 0;
    private volatile boolean playing = false;
    private Thread playbackThread;

    /** Always true - this player has no files to be missing. */
    public boolean isAvailable() {
        return true;
    }

    public boolean hasMultipleTracks() {
        return PRESET_NAMES.length > 1;
    }

    public String currentPresetName() {
        return PRESET_NAMES[currentPresetIndex];
    }

    /** Starts or stops playback. Returns true if now playing, false if now stopped. */
    public boolean toggle() {
        if (playing) {
            stop();
            return false;
        } else {
            start();
            return true;
        }
    }

    private void start() {
        playing = true;
        playbackThread = new Thread(this::runPlaybackLoop, "petalos-ambient-audio");
        playbackThread.setDaemon(true);
        playbackThread.start();
    }

    /** Stops playback entirely (used when the day ends or the app closes). */
    public void stop() {
        playing = false;
        if (playbackThread != null) {
            playbackThread.interrupt();
            playbackThread = null;
        }
    }

    /** Switches to the next ambient preset, restarting playback if it was already running. */
    public void next() {
        currentPresetIndex = (currentPresetIndex + 1) % PRESET_NAMES.length;
        if (playing) {
            stop();
            start();
        }
    }

    private void runPlaybackLoop() {
        AudioFormat format = new AudioFormat(SAMPLE_RATE, 16, 1, true, false);
        try (SourceDataLine line = AudioSystem.getSourceDataLine(format)) {
            line.open(format);
            line.start();

            double[] freqs = PRESET_FREQUENCIES_HZ[currentPresetIndex];
            double phaseA = 0.0;
            double phaseB = 0.0;
            byte[] buffer = new byte[4096];

            while (playing && !Thread.currentThread().isInterrupted()) {
                for (int i = 0; i < buffer.length / 2; i++) {
                    double sample = 0.16 * Math.sin(phaseA) + 0.10 * Math.sin(phaseB);
                    phaseA += 2 * Math.PI * freqs[0] / SAMPLE_RATE;
                    phaseB += 2 * Math.PI * freqs[1] / SAMPLE_RATE;

                    short pcm = (short) Math.round(sample * Short.MAX_VALUE);
                    buffer[i * 2] = (byte) (pcm & 0xFF);
                    buffer[i * 2 + 1] = (byte) ((pcm >> 8) & 0xFF);
                }
                line.write(buffer, 0, buffer.length);
            }

            line.drain();
            line.stop();

        } catch (LineUnavailableException e) {
            System.err.println("No audio output line available - ambient sound disabled for this session.");
            playing = false;
        }
    }
}

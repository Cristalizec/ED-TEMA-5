package com.amilcarsystems.soundsortfx.entity;


import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

public class SoundEngine {

    public static void playTone(int value) {
        // Mapeo: número -> frecuencia
        float frequency = 200 + (value * 5);
        float duration = 100; // milisegundos

        try {
            byte[] buf = new byte[1];
            AudioFormat af = new AudioFormat(
                    8000f, // sample rate
                    8,     // sample size
                    1,     // mono
                    true,
                    false
            );

            SourceDataLine sdl = AudioSystem.getSourceDataLine(af);
            sdl.open(af);
            sdl.start();

            for (int i = 0; i < duration * 8; i++) {
                double angle = i / (8000f / frequency) * 2.0 * Math.PI;
                buf[0] = (byte) (Math.sin(angle) * 100);
                sdl.write(buf, 0, 1);
            }

            sdl.drain();
            sdl.stop();
            sdl.close();

        } catch (Exception ignored) {
        }
    }
}

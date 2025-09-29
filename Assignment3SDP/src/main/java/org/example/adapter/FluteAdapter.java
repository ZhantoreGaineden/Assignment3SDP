package org.example.adapter;

import org.example.interfaces.Instrument;
import org.example.instruments.Flute;

/**
 * Adapter class.
 * Adapts the Flute class (Adapter) to the Instrument interface (Target).
 * Converts the incompatible "blow()" method into the expected "play()".
 */
public class FluteAdapter implements Instrument {
    private final Flute flute;

    public FluteAdapter(Flute flute) {
        this.flute = flute;
    }

    @Override
    public void play() {
        // Translate the call from play() to blow()
        flute.blow();
    }
}

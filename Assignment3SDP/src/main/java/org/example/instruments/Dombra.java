package org.example.instruments;

import org.example.interfaces.Instrument;

/**
 * Concrete implementation of Instrument.
 * Represents a traditional Kazakh Dombra.
 */
public class Dombra implements Instrument {
    @Override
    public void play() {
        System.out.println("🎶 Playing the traditional Dombra");
    }
}

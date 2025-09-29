package org.example.instruments;

/**
 * Adaptee.
 * This class has a different interface (blow()),
 * which is not compatible with the expected Instrument interface.
 */
public class Flute {
    public void blow() {
        System.out.println("🎶 Playing the Flute by blowing air");
    }
}

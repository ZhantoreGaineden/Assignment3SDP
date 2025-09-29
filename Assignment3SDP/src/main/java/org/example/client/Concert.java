package org.example.client;

import org.example.interfaces.Instrument;
import org.example.instruments.Dombra;
import org.example.instruments.Sazsyrnai;
import org.example.instruments.Flute;
import org.example.adapter.FluteAdapter;

/**
 * Client code.
 * The Concert class expects to work with instruments
 * through the Instrument interface.
 * It does not know about adapters or incompatible classes.
 */
public class Concert {
    public static void main(String[] args) {
        // Directly compatible instruments
        Instrument dombra = new Dombra();
        Instrument sazsyrnai = new Sazsyrnai();

        // Incompatible instrument Flute
        Flute flute = new Flute();

        // Wrap Flute in an Adapter so it becomes an Instrument
        Instrument fluteAdapter = new FluteAdapter(flute);

        // Client code uses only Instrument interface
        System.out.println("=== Concert Start ===");
        dombra.play();
        sazsyrnai.play();
        fluteAdapter.play(); // Works as if Flute were a normal Instrument
    }
}

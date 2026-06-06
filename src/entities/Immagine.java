package entities;

import interfaces.RegolaLuminosita;
import interfaces.Show;

public class Immagine extends ElementoMultimediale implements RegolaLuminosita, Show {
    private int luminosita;

    public Immagine(String titolo, int luminosita) {
        super(titolo);
        this.luminosita = luminosita;
    }

    @Override
    public void diminuisciLuminosita() {
        if (luminosita > 0) {
            luminosita--;
        }
    }

    @Override
    public void aumentaLuminosita() {
        if (luminosita < 10) {
            luminosita++;
        }
    }

    @Override
    public void show() {
        StringBuilder output = new StringBuilder(titolo);

        for (int i = 0; i < luminosita; i++) {
            output.append("*");
        }

        System.out.println(output);
    }
}

package entities;

import interfaces.Player;
import interfaces.RegolaLuminosita;

public class Video extends ElementoMultimediale implements Player, RegolaLuminosita {
    private int durata;
    private int volume;
    private int luminosita;

    public Video(String titolo, int durata, int volume, int luminosita) {
        super(titolo);
        this.durata = durata;
        this.volume = volume;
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
    public void play() {
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < durata; i++) {
            output.append("\n").append(titolo).append(" ");

            for (int j = 0; j < volume; j++) {
                output.append("!");
            }

            for (int k = 0; k < luminosita; k++) {
                output.append("*");
            }
        }
        System.out.println(output);
    }
}

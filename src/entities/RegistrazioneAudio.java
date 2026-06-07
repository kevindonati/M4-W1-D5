package entities;

import interfaces.Player;
import interfaces.RegolaVolume;

public class RegistrazioneAudio extends ElementoMultimediale implements Player, RegolaVolume {
    private int durata;
    private int volume;

    public RegistrazioneAudio(String titolo, int durata, int volume) {
        super(titolo);
        this.durata = durata;
        this.volume = volume;
    }

    @Override
    public void abbassaVolume() {
        if (volume > 0) {
            volume--;
        }
    }

    @Override
    public void alzaVolume() {
        if (volume < 10) {
            volume++;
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
        }
        System.out.println(output);
    }
}

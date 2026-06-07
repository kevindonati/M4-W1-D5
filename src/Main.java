import entities.ElementoMultimediale;
import entities.Immagine;
import entities.RegistrazioneAudio;
import entities.Video;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RegistrazioneAudio RegistrazioneAudio1 = new RegistrazioneAudio("registrazione audio 05/06/2026", 13, 8);
        Video video1 = new Video("Vlog giappone parte 1", 12, 7, 5);
        Video video2 = new Video("Vlog giappone parte 2", 16, 5, 2);
        Immagine immagine = new Immagine("Quadro Monet", 5);
        Immagine immagine2 = new Immagine("Quadro Picasso", 7);

        ElementoMultimediale[] array = {RegistrazioneAudio1, video1, video2, immagine, immagine2};

        int num = 1;
        do {
            System.out.println("Scegli un numero da 1 a 5 per riprodurre qualcosa (0 per annullare)");
            num = Integer.parseInt(scanner.nextLine());

            if (num != 0) {
                if (array[num - 1] instanceof Immagine) {
                    ((Immagine) array[num - 1]).show();
                } else if (array[num - 1] instanceof Video) {
                    ((Video) array[num - 1]).play();
                } else if (array[num - 1] instanceof RegistrazioneAudio) {
                    ((RegistrazioneAudio) array[num - 1]).play();
                }
            } else {
                break;
            }
        } while (true);
    }
}

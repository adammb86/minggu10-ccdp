package before;

import java.time.LocalDate;

import model.Tamu;
import model.TipeKamar;

public class BeforeDemo {
    public static void main(String[] args) {
        Tamu sinta = new Tamu("Sinta", "0813-3333");
        System.out.println("Diinginkan: sarapan ya, extra bed tidak");
        Reservasi r = new Reservasi(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3), 2, 1, false, true, "", null);
        System.out.println(r);
        System.out.println("Ups: argumen sarapan dan extraBed tertukar, tetapi tetap compile.");
    }
}

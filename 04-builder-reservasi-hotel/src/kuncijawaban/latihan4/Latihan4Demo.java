package kuncijawaban.latihan4;

import java.time.LocalDate;

import model.Tamu;

public class Latihan4Demo {
    public static void main(String[] args) {
        Tamu rina = new Tamu("Rina", "0814-4444");
        System.out.println(PaketReservasi.bulanMadu(rina, LocalDate.now().plusDays(5)).build());
        System.out.println(PaketReservasi.bulanMadu(rina, LocalDate.now().plusDays(5)).jumlahMalam(3).build());
    }
}

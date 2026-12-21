package kuncijawaban.latihan4;

public class Latihan4Demo {
    public static void main(String[] args) {
        new PapanDisplay(new FakeSumberNomor()).tampilkan();
        System.out.println("Singleton asli: nomor terakhir " + PenomoranAntrean.getInstance().nomorTerakhir());
    }
}

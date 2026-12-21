package kuncijawaban.latihan4;

public class PapanDisplay {
    private final SumberNomor sumber;

    public PapanDisplay(SumberNomor sumber) {
        this.sumber = sumber;
    }

    public void tampilkan() {
        System.out.println("Display: " + sumber.nomorTerakhir());
    }
}

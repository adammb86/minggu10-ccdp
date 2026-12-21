package injection;

public class PapanDisplay {
    private final PenomoranAntrean penomoran;

    public PapanDisplay(PenomoranAntrean penomoran) {
        this.penomoran = penomoran;
    }

    public void tampilkan() {
        System.out.println("Papan display: nomor terakhir " + penomoran.nomorTerakhir());
    }
}

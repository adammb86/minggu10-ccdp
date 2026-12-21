package before;

public class PapanDisplay {
    private final PenomoranAntrean penomoran = new PenomoranAntrean();

    public void tampilkan() {
        System.out.println("Papan display: nomor terakhir " + penomoran.nomorTerakhir());
    }
}

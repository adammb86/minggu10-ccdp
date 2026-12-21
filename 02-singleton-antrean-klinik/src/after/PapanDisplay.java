package after;

public class PapanDisplay {
    private final PenomoranAntrean penomoran = PenomoranAntrean.getInstance();

    public void tampilkan() {
        System.out.println("Papan display: nomor terakhir " + penomoran.nomorTerakhir());
    }
}

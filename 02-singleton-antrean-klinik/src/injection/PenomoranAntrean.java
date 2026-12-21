package injection;

public class PenomoranAntrean {
    private int nomor = 0;

    public String ambilNomor() {
        nomor++;
        return String.format("A-%03d", nomor);
    }

    public String nomorTerakhir() {
        if (nomor == 0) {
            return "belum ada";
        }
        return String.format("A-%03d", nomor);
    }
}

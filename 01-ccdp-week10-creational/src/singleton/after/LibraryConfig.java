package singleton.after;

public class LibraryConfig {
    private double fineRate = 0.01;

    // (1) constructor private
    private LibraryConfig() { }

    // (2) satu field static
    private static LibraryConfig instance;

    // (3) satu pintu akses
    public static LibraryConfig getInstance() {
        // (4) dibuat saat pertama dipakai
        if (instance == null) instance = new LibraryConfig();
        return instance;
    }

    public double getFineRate() {
        return fineRate;
    }

    public void setFineRate(double r) {
        fineRate = r;
    }
}

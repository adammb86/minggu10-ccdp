package singleton.before;

public class LibraryConfig {
    private double fineRate = 0.01;

    public LibraryConfig() { }

    public double getFineRate() {
        return fineRate;
    }

    public void setFineRate(double r) {
        fineRate = r;
    }
}

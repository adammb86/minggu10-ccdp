package kuncijawaban.latihan1;

public class LibraryConfig {
    private double fineRate = 0.01;
    private int maxLoanDays = 14;

    private LibraryConfig() { }

    private static LibraryConfig instance;

    public static LibraryConfig getInstance() {
        if (instance == null) instance = new LibraryConfig();
        return instance;
    }

    public double getFineRate() {
        return fineRate;
    }

    public void setFineRate(double r) {
        fineRate = r;
    }

    public int getMaxLoanDays() {
        return maxLoanDays;
    }

    public void setMaxLoanDays(int d) {
        maxLoanDays = d;
    }
}

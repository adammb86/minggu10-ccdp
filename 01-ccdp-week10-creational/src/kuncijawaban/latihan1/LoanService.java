package kuncijawaban.latihan1;

public class LoanService {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public void cetakBatas() {
        System.out.println("LoanService max loan days: " + config.getMaxLoanDays());
    }
}

package kuncijawaban.latihan1;

public class AdminPage {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public void ubahFineRate(double r) {
        config.setFineRate(r);
        System.out.println("Admin saved fine rate: " + config.getFineRate());
    }

    public void ubahMaxLoanDays(int d) {
        config.setMaxLoanDays(d);
        System.out.println("Admin saved max loan days: " + config.getMaxLoanDays());
    }
}

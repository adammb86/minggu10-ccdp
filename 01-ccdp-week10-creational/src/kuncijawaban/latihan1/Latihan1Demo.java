package kuncijawaban.latihan1;

public class Latihan1Demo {
    public static void main(String[] args) {
        new AdminPage().ubahMaxLoanDays(21);
        new LoanService().cetakBatas();
        System.out.println("Same object? " + (LibraryConfig.getInstance() == LibraryConfig.getInstance()));
    }
}

package singleton.before;

import model.Buku;

public class BeforeSingletonDemo {
    public static void main(String[] args) {
        Buku buku = new Buku("Clean Code", 10000);
        new AdminPage().ubahFineRate(0.02);
        double fee = new LateFeeCalculator().hitung(buku, 2);
        System.out.println("Fee for Rp" + buku.getHarga() + ", 2 days late: " + fee);
        new ReportService().cetak();
    }
}

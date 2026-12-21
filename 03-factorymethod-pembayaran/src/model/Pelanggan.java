package model;

public class Pelanggan {
    private String nama;
    private String telepon;
    private String digitKartu;

    public Pelanggan(String nama, String telepon, String digitKartu) {
        this.nama = nama;
        this.telepon = telepon;
        this.digitKartu = digitKartu;
    }

    public String getNama() {
        return nama;
    }

    public String getTelepon() {
        return telepon;
    }

    public String getDigitKartu() {
        return digitKartu;
    }
}

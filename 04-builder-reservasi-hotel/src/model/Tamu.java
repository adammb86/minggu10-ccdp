package model;

public class Tamu {
    private String nama;
    private String telepon;

    public Tamu(String nama, String telepon) {
        this.nama = nama;
        this.telepon = telepon;
    }

    public String getNama() {
        return nama;
    }

    public String getTelepon() {
        return telepon;
    }
}

package model;

public class Buku {
    private String judul;
    private int harga;

    public Buku(String judul, int harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public int getHarga() {
        return harga;
    }
}

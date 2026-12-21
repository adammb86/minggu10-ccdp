package model;

public class Paket {
    private String id;
    private String alamat;

    public Paket(String id, String alamat) {
        this.id = id;
        this.alamat = alamat;
    }

    public String getId() {
        return id;
    }

    public String getAlamat() {
        return alamat;
    }
}

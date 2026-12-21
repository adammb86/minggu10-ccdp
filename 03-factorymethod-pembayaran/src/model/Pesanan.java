package model;

public class Pesanan {
    private String id;
    private Pelanggan pelanggan;
    private long total;

    public Pesanan(String id, Pelanggan pelanggan, long total) {
        this.id = id;
        this.pelanggan = pelanggan;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public long getTotal() {
        return total;
    }
}

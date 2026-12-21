package model;

public enum UkuranPizza {
    KECIL(50000),
    SEDANG(80000),
    BESAR(120000);

    private final long harga;

    UkuranPizza(long harga) {
        this.harga = harga;
    }

    public long getHarga() {
        return harga;
    }
}

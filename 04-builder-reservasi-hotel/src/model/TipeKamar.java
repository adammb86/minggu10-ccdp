package model;

public enum TipeKamar {
    STANDARD(600000, 2),
    DELUXE(900000, 2),
    SUITE(1500000, 4);

    private final long hargaPerMalam;
    private final int kapasitas;

    TipeKamar(long hargaPerMalam, int kapasitas) {
        this.hargaPerMalam = hargaPerMalam;
        this.kapasitas = kapasitas;
    }

    public long getHargaPerMalam() {
        return hargaPerMalam;
    }

    public int getKapasitas() {
        return kapasitas;
    }
}

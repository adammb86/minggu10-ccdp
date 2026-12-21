package enumversion;

import java.util.concurrent.atomic.AtomicInteger;

public enum PenomoranAntrean {
    INSTANCE;

    private final AtomicInteger nomor = new AtomicInteger();

    public String ambilNomor() {
        return String.format("A-%03d", nomor.incrementAndGet());
    }
}

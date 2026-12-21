package kuncijawaban.latihan2;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class PenomoranAntrean {
    private final Map<String, String> prefix;
    private final ConcurrentHashMap<String, AtomicInteger> counter;

    private PenomoranAntrean() {
        Map<String, String> p = new ConcurrentHashMap<String, String>();
        p.put("UMUM", "A");
        p.put("GIGI", "B");
        prefix = p;
        counter = new ConcurrentHashMap<String, AtomicInteger>();
    }

    private static class Holder {
        static final PenomoranAntrean INSTANCE = new PenomoranAntrean();
    }

    public static PenomoranAntrean getInstance() {
        return Holder.INSTANCE;
    }

    public String ambilNomor(String poli) {
        String pref = prefix.get(poli);
        if (pref == null) {
            throw new IllegalArgumentException("poli tidak dikenal: " + poli);
        }
        AtomicInteger c = counter.computeIfAbsent(poli, k -> new AtomicInteger());
        return pref + "-" + String.format("%03d", c.incrementAndGet());
    }
}

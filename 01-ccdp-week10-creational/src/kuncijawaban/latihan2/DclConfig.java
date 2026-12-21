package kuncijawaban.latihan2;

import java.util.concurrent.atomic.AtomicInteger;

public class DclConfig {
    private static volatile DclConfig instance;
    public static final AtomicInteger CREATED = new AtomicInteger();

    private DclConfig() {
        CREATED.incrementAndGet();
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static DclConfig getInstance() {
        if (instance == null) {
            synchronized (DclConfig.class) {
                if (instance == null) instance = new DclConfig();
            }
        }
        return instance;
    }
}

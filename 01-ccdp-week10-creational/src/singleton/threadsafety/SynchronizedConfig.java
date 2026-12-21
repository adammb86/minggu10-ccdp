package singleton.threadsafety;

public class SynchronizedConfig {
    private static SynchronizedConfig instance;

    private SynchronizedConfig() {
        InstanceCounter.SYNC.incrementAndGet();
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static synchronized SynchronizedConfig getInstance() {
        if (instance == null) instance = new SynchronizedConfig();
        return instance;
    }

    public double getFineRate() {
        return 0.01;
    }
}

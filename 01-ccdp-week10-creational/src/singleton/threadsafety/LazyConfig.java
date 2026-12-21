package singleton.threadsafety;

public class LazyConfig {
    private static LazyConfig instance;

    private LazyConfig() {
        InstanceCounter.LAZY.incrementAndGet();
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static LazyConfig getInstance() {
        if (instance == null) instance = new LazyConfig();
        return instance;
    }

    public double getFineRate() {
        return 0.01;
    }
}

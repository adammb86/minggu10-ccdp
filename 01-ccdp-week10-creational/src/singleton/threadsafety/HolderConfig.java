package singleton.threadsafety;

public class HolderConfig {
    private static class Holder {
        static final HolderConfig INSTANCE = new HolderConfig();
    }

    private HolderConfig() {
        InstanceCounter.HOLDER.incrementAndGet();
    }

    public static HolderConfig getInstance() {
        return Holder.INSTANCE;
    }

    public double getFineRate() {
        return 0.01;
    }
}

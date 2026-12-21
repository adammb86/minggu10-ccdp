package singleton.threadsafety;

public enum EnumConfig {
    INSTANCE;

    EnumConfig() {
        InstanceCounter.ENUM.incrementAndGet();
    }

    public double getFineRate() {
        return 0.01;
    }
}

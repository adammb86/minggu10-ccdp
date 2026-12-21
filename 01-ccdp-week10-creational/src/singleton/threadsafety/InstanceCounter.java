package singleton.threadsafety;

import java.util.concurrent.atomic.AtomicInteger;

public class InstanceCounter {
    public static final AtomicInteger LAZY = new AtomicInteger();
    public static final AtomicInteger SYNC = new AtomicInteger();
    public static final AtomicInteger HOLDER = new AtomicInteger();
    public static final AtomicInteger ENUM = new AtomicInteger();
}

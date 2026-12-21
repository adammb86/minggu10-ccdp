public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Before ===");
        before.BeforeDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== After (Singleton) ===");
        after.AfterDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Thread Safety ===");
        threadsafety.ConcurrencyDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Enum ===");
        enumversion.EnumDemo.main(new String[0]);
        System.out.println();
    }
}

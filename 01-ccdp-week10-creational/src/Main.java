public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Singleton: before ===");
        singleton.before.BeforeSingletonDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Singleton: after ===");
        singleton.after.AfterSingletonDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Singleton: Cookies ===");
        singleton.cookies.CookiesDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Singleton: thread safety ===");
        singleton.threadsafety.ThreadSafetyDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Factory Method: before ===");
        factorymethod.before.BeforeFactoryDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Factory Method: simple factory ===");
        factorymethod.simplefactory.SimpleFactoryDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Factory Method ===");
        factorymethod.FactoryMethodDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Builder: before ===");
        builder.before.BeforeBuilderDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Builder ===");
        builder.BuilderDemo.main(new String[0]);
        System.out.println();
    }
}

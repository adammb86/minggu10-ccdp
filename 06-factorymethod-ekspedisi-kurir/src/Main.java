public class Main {
    public static void main(String[] args) {
        System.out.println("=== Before ===");
        before.BeforeDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Simple Factory ===");
        simplefactory.SimpleFactoryDemo.main(new String[0]);
        System.out.println();

        System.out.println("=== Factory Method ===");
        factorymethod.FactoryMethodDemo.main(new String[0]);
        System.out.println();
    }
}

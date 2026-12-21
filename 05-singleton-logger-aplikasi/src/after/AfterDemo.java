package after;

public class AfterDemo {
    public static void main(String[] args) {
        new AuthService().login("budi");
        new OrderService().buatPesanan("INV-001");
        Logger.getInstance().cetakSemua();
        System.out.println("Same object? " + (Logger.getInstance() == Logger.getInstance()));
    }
}

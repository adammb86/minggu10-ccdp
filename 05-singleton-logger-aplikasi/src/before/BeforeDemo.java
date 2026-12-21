package before;

public class BeforeDemo {
    public static void main(String[] args) {
        new AuthService().login("budi");
        new OrderService().buatPesanan("INV-001");
        new Logger().cetakSemua();
    }
}

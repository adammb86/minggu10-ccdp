package before;

public class OrderService {
    private final Logger logger = new Logger();

    public void buatPesanan(String id) {
        logger.tambah("order: pesanan " + id + " dibuat");
    }
}

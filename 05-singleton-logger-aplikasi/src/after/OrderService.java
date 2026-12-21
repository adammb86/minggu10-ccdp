package after;

public class OrderService {
    private final Logger logger = Logger.getInstance();

    public void buatPesanan(String id) {
        logger.tambah("order: pesanan " + id + " dibuat");
    }
}

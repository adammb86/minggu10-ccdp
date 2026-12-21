package singleton.after;

public class ReportService {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public void cetak() {
        System.out.println("Report shows fine rate: " + config.getFineRate());
    }
}

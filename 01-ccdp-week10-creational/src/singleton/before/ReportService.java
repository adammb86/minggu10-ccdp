package singleton.before;

public class ReportService {
    private final LibraryConfig config = new LibraryConfig();

    public void cetak() {
        System.out.println("Report shows fine rate: " + config.getFineRate());
    }
}

package singleton.before;

public class AdminPage {
    private final LibraryConfig config = new LibraryConfig();

    public void ubahFineRate(double r) {
        config.setFineRate(r);
        System.out.println("Admin saved fine rate: " + config.getFineRate());
    }
}

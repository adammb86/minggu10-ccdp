package singleton.after;

public class AdminPage {
    private final LibraryConfig config = LibraryConfig.getInstance();

    public void ubahFineRate(double r) {
        config.setFineRate(r);
        System.out.println("Admin saved fine rate: " + config.getFineRate());
    }
}

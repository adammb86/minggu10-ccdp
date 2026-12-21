package after;

public class AuthService {
    private final Logger logger = Logger.getInstance();

    public void login(String user) {
        logger.tambah("auth: user " + user + " login");
    }
}

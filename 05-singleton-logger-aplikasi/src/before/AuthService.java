package before;

public class AuthService {
    private final Logger logger = new Logger();

    public void login(String user) {
        logger.tambah("auth: user " + user + " login");
    }
}

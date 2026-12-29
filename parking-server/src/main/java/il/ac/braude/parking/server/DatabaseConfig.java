package il.ac.braude.parking.server;

/**
 * Centralized MySQL configuration (Server module only).
 * Configure the connection with environment variables: DB_URL, DB_USER, DB_PASSWORD.
 */
public final class DatabaseConfig {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/smart_campus_parking?serverTimezone=Asia/Jerusalem&useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DEFAULT_USER = "root";
    private DatabaseConfig() {
    }

    public static String getUrl() {
        return System.getenv().getOrDefault("DB_URL", DEFAULT_URL);
    }

    public static String getUser() {
        return System.getenv().getOrDefault("DB_USER", DEFAULT_USER);
    }

    public static String getPassword() {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD environment variable must be set");
        }
        return password;
    }
}

package config;

import java.io.InputStream;
import java.util.Properties;

public final class DbConfig {

    private static final Properties PROPS = load();

    private DbConfig() {
    }

    public static String getUrl() {
        return getRequired("db.url");
    }

    public static String getUser() {
        return getRequired("db.user");
    }

    public static String getPassword() {
        return getRequired("db.password");
    }

    private static String getRequired(String key) {
        String value = PROPS.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required DB config: " + key);
        }
        return value;
    }

    private static Properties load() {
        try (InputStream in = DbConfig.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException("db.properties not found on classpath");
            }
            Properties props = new Properties();
            props.load(in);
            return props;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load db.properties", e);
        }
    }
}

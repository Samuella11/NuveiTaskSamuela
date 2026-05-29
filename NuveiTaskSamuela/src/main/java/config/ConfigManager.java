package config;

import java.util.ResourceBundle;

public class ConfigManager {
    private static final ResourceBundle CONFIG = ResourceBundle.getBundle("config");

    public static String get(String key) {
        return CONFIG.getString(key);
    }

    public static String getGithubUsername() {
        return get("github.username");
    }

    public static String getToken() {
        return get("token");
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String getLimitedToken() {
        return get("limited.token");
    }
}
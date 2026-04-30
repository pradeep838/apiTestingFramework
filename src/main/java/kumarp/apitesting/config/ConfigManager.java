package kumarp.apitesting.config;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {

    private static volatile ConfigManager instance;
    private final Properties properties;

    private ConfigManager() {
        properties = loadProperties();
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    private Properties loadProperties() {
        String env = System.getProperty("env", "qa").toLowerCase();
        String fileName = "config/" + env + ".properties";

        Properties props = new Properties();

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("Config file not found: " + fileName);
            }

            props.load(input);
            System.out.println("Loaded config for environment: " + env);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file: " + fileName, e);
        }

        return props;
    }

    public String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Key not found in config: " + key);
        }
        return value;
    }

    public String getOrDefault(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}
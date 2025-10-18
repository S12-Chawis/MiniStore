package util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DBPropertiesLoader {
    private static final Properties props = new Properties();

    static {
        try (InputStream is = DBPropertiesLoader.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (is == null) {
                throw new RuntimeException("db.properties not found in classpath");
            }
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Error loading db.properties: " + e.getMessage(), e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}

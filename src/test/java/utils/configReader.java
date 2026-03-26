package utils;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class configReader {
    private static Properties properties;

    public static Properties loadProperties() {
        if (properties == null) { // load only once
            properties = new Properties();
            try (FileReader file = new FileReader("src/test/resources/serenity.properties")) {
                properties.load(file);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return properties;
    }

    public static String getProperty(String key) {
        return loadProperties().getProperty(key);
    }
}

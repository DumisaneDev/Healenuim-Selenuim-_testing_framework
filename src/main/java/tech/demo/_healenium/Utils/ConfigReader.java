package tech.demo._healenium.Utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static final Logger log = LoggerFactory.getLogger(ConfigReader.class);
    private static Properties properties;

    static void LoadProperties()
    {
        try(FileInputStream fis = new FileInputStream("src/test/resources/Config/config.properties"))
        {
            properties = new Properties();
            properties.load(fis);
        }
        catch (IOException e)
        {
            log.error("CRITICAL: Failed to load Config file");
            throw new RuntimeException();
        }
    }

    public static String getProperty(String key) {
        if(properties == null) LoadProperties();
        return properties.getProperty(key);
    }
}

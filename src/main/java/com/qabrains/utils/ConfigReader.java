package com.qabrains.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private  Properties properties;

    public ConfigReader() {

        try (FileInputStream fis =
                    new FileInputStream(
                            "src/test/resources/config.properties"))
        {

            properties = new Properties();

            properties.load(fis);

        } catch (IOException e) {

        	throw new RuntimeException(
                    "Unable to load config.properties file.",
                    e);
        }
    }
    
    /**
     * Returns the value of a key
     * Example:
     * getProperty("username")
     */

    public String getProperty(String key) {

        return properties.getProperty(key);
    }
}

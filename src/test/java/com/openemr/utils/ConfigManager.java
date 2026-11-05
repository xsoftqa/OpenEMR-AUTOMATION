package com.openemr.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    
    private static final Properties properties = new Properties();
    private static ConfigManager instance;
    
    private ConfigManager() {
        loadProperties();
    }
    
    public static ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }
    
    private void loadProperties() {
        // Load serenity.properties
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("serenity.properties")) {
            if (input != null) {
                properties.load(input);
            }
        } catch (IOException e) {
            System.err.println("Error loading serenity.properties: " + e.getMessage());
        }
        
        // Load system properties (these override file properties)
        properties.putAll(System.getProperties());
    }
    
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
    
    public String getBaseUrl() {
        return getProperty("webdriver.base.url",
            "https://demo.openemr.io/openemr/interface/login/login.php?site=default");
    }
    
    public String getUsername() {
        return getProperty("test.username", "admin");
    }
    
    public String getPassword() {
        return getProperty("test.password", "pass");
    }
    
    public String getBrowser() {
        return getProperty("webdriver.driver", "chrome");
    }
    
    public int getImplicitWait() {
        return Integer.parseInt(getProperty("webdriver.timeouts.implicitlywait", "10000"));
    }
    
    public int getExplicitWait() {
        return Integer.parseInt(getProperty("webdriver.wait.for.timeout", "30000"));
    }
    
    public String getEnvironment() {
        return getProperty("environment", "demo");
    }
}

package com.openemr.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

public class WebDriverUtils {
    
    private static final ConfigManager config = ConfigManager.getInstance();
    
    public static WebDriver createDriver() {
        String browser = config.getBrowser().toLowerCase();
        WebDriver driver;
        
        switch (browser) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "firefox":
                driver = createFirefoxDriver();
                break;
            case "edge":
                driver = createEdgeDriver();
                break;
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        
        configureDriver(driver);
        return driver;
    }
    
    private static WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        
        // Add Chrome options for better stability
        options.addArguments("--start-maximized");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-browser-side-navigation");
        options.addArguments("--disable-gpu");
        
        // For headless mode (uncomment if needed)
        // options.addArguments("--headless");
        
        return new ChromeDriver(options);
    }
    
    private static WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        
        // For headless mode (uncomment if needed)
        // options.addArguments("--headless");
        
        return new FirefoxDriver(options);
    }
    
    private static WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        
        options.addArguments("--start-maximized");
        options.addArguments("--disable-extensions");
        
        return new EdgeDriver(options);
    }
    
    private static void configureDriver(WebDriver driver) {
        // Set implicit wait
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofMillis(config.getImplicitWait()));
        
        // Set page load timeout
        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofMillis(config.getExplicitWait()));
        
        // Maximize window
        driver.manage().window().maximize();
    }
    
    public static void quitDriver(WebDriver driver) {
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                System.err.println("Error quitting driver: " + e.getMessage());
            }
        }
    }
}

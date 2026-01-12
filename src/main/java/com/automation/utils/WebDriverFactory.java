package com.automation.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * WebDriver Factory class to manage WebDriver instantiation
 */
public class WebDriverFactory {

    private static final Logger logger = LogManager.getLogger(WebDriverFactory.class);

    /**
     * Create WebDriver instance based on browser type
     */
    public static WebDriver createDriver(String browserType) {
        WebDriver driver = null;

        try {
            if (browserType == null || browserType.isEmpty()) {
                browserType = "chrome";
            }

            switch (browserType.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    logger.info("Chrome browser initialized");
                    break;

                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    logger.info("Firefox browser initialized");
                    break;

                default:
                    logger.warn("Browser type not recognized, defaulting to Chrome");
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
            }

            // Set implicit wait and maximize window
            driver.manage().window().maximize();
            logger.info("WebDriver initialized successfully");

        } catch (Exception e) {
            logger.error("Failed to initialize WebDriver: " + e.getMessage(), e);
        }

        return driver;
    }

    /**
     * Close WebDriver instance
     */
    public static void quitDriver(WebDriver driver) {
        try {
            if (driver != null) {
                driver.quit();
                logger.info("WebDriver closed successfully");
            }
        } catch (Exception e) {
            logger.error("Error while closing WebDriver: " + e.getMessage(), e);
        }
    }
}

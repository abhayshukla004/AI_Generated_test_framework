package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object Model for Google Homepage
 */
public class GoogleHomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(name = "q")
    private WebElement searchBox;

    @FindBy(name = "btnK")
    private WebElement searchButton;

    /**
     * Constructor to initialize WebDriver and PageFactory
     */
    public GoogleHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Navigate to Google homepage
     */
    public void navigateToGoogle() {
        driver.navigate().to("https://www.google.com");
    }

    /**
     * Verify Google page is loaded by checking page title
     */
    public boolean isPageLoaded() {
        try {
            wait.until(ExpectedConditions.titleContains("Google"));
            return driver.getTitle().contains("Google");
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get the current page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Verify search box is visible
     */
    public boolean isSearchBoxVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(searchBox));
            return searchBox.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Perform search operation
     */
    public void searchFor(String searchTerm) {
        wait.until(ExpectedConditions.visibilityOf(searchBox));
        searchBox.sendKeys(searchTerm);
        searchButton.click();
    }
}

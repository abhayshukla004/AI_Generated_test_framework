package com.automation.stepdefinitions;

import com.automation.pages.GoogleHomePage;
import com.automation.utils.WebDriverFactory;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Step Definitions for Google Search Feature
 */
public class GoogleSearchSteps {

    private static final Logger logger = LogManager.getLogger(GoogleSearchSteps.class);
    private WebDriver driver;
    private GoogleHomePage googleHomePage;

    /**
     * Setup: Initialize WebDriver before each scenario
     */
    @Before
    public void setUp() {
        logger.info("Starting test scenario");
        driver = WebDriverFactory.createDriver("chrome");
        googleHomePage = new GoogleHomePage(driver);
    }

    /**
     * Teardown: Close WebDriver after each scenario
     */
    @After
    public void tearDown() {
        logger.info("Ending test scenario");
        WebDriverFactory.quitDriver(driver);
    }

    /**
     * Step: User navigates to Google homepage
     */
    @Given("User navigates to Google homepage")
    public void userNavigatesToGoogle() {
        logger.info("Navigating to Google homepage");
        googleHomePage.navigateToGoogle();
    }

    /**
     * Step: User verifies Google page is loaded
     */
    @When("User verifies Google page is loaded")
    public void userVerifiesGooglePageLoaded() {
        logger.info("Verifying Google page is loaded");
        boolean isLoaded = googleHomePage.isPageLoaded();
        Assert.assertTrue(isLoaded, "Google page failed to load");
        logger.info("Google page loaded successfully with title: " + googleHomePage.getPageTitle());
    }

    /**
     * Step: Application should display Google search page
     */
    @Then("Application should display Google search page")
    public void applicationDisplaysGoogleSearchPage() {
        logger.info("Verifying Google search page is displayed");
        boolean isSearchBoxVisible = googleHomePage.isSearchBoxVisible();
        Assert.assertTrue(isSearchBoxVisible, "Google search box is not visible");
        logger.info("Google search page displayed successfully");
    }
}

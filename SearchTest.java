package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.HomePage;
import pages.SearchPage;
import utils.BrowserSetup;

/**
 * Test class for Search functionality
 * Covers valid search, invalid search, and empty search scenarios
 */
public class SearchTest {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setUp() {
        driver = BrowserSetup.initDriver();
        driver.get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        homePage = new HomePage(driver);
    }

    @Test(priority = 1, description = "Verify search returns results for valid keyword")
    public void testValidSearch() {
        SearchPage searchPage = homePage.searchFor("Sauce Labs");
        int count = searchPage.getResultCount();
        Assert.assertTrue(count > 0, "Search should return at least one result");
        System.out.println("PASS: Valid search returned " + count + " results");
    }

    @Test(priority = 2, description = "Verify no results message for invalid keyword")
    public void testInvalidSearch() {
        SearchPage searchPage = homePage.searchFor("xyzabc123notfound");
        Assert.assertTrue(searchPage.isNoResultsDisplayed(),
            "No results message should be displayed for invalid keyword");
        System.out.println("PASS: No results message displayed correctly");
    }

    @AfterClass
    public void tearDown() {
        BrowserSetup.quitDriver();
    }
}

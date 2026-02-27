package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import pages.HomePage;
import utils.BrowserSetup;

/**
 * Test class for Login Page
 * Covers valid login, invalid login, and blank field scenarios
 */
public class LoginTest {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeClass
    public void setUp() {
        driver = BrowserSetup.initDriver();
        driver.get("https://www.saucedemo.com"); // Demo site for practice
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        HomePage homePage = loginPage.clickLogin();
        Assert.assertTrue(homePage.isDashboardDisplayed(),
            "Dashboard should be displayed after valid login");
        System.out.println("PASS: Valid login successful");
    }

    @Test(priority = 2, description = "Verify error message with invalid credentials")
    public void testInvalidLogin() {
        driver.get("https://www.saucedemo.com");
        loginPage = new LoginPage(driver);
        loginPage.enterUsername("wrong_user");
        loginPage.enterPassword("wrong_pass");
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username and password do not match"),
            "Error message should be displayed for invalid credentials");
        System.out.println("PASS: Invalid login shows correct error message");
    }

    @Test(priority = 3, description = "Verify error message with blank credentials")
    public void testBlankLogin() {
        driver.get("https://www.saucedemo.com");
        loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        Assert.assertFalse(error.isEmpty(),
            "Error message should appear for blank credentials");
        System.out.println("PASS: Blank login shows error message");
    }

    @AfterClass
    public void tearDown() {
        BrowserSetup.quitDriver();
    }
}

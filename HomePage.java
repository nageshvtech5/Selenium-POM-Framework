package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object Model class for Home Page
 * Contains all web elements and actions for Home Page functionality
 */
public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By dashboardHeader = By.xpath("//h1[contains(text(),'Dashboard')]");
    private By searchBox       = By.id("search");
    private By searchButton    = By.id("search-btn");
    private By logoutButton    = By.id("logout");
    private By userGreeting    = By.cssSelector(".user-greeting");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Actions
    public boolean isDashboardDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader))
                   .isDisplayed();
    }

    public String getUserGreeting() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(userGreeting))
                   .getText();
    }

    public SearchPage searchFor(String keyword) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(keyword);
        driver.findElement(searchButton).click();
        return new SearchPage(driver);
    }

    public void logout() {
        driver.findElement(logoutButton).click();
    }
}

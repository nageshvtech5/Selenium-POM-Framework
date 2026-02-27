package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

/**
 * Page Object Model class for Search Results Page
 * Contains all web elements and actions for Search functionality
 */
public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By searchResults    = By.cssSelector(".search-result-item");
    private By noResultsMessage = By.cssSelector(".no-results");
    private By resultCount      = By.cssSelector(".result-count");

    // Constructor
    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Actions
    public int getResultCount() {
        List<WebElement> results = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(searchResults)
        );
        return results.size();
    }

    public boolean isNoResultsDisplayed() {
        return driver.findElements(noResultsMessage).size() > 0;
    }

    public String getResultCountText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(resultCount))
                   .getText();
    }
}

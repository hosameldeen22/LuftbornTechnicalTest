package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SearchResultsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By resultsCountHeading = By.cssSelector("h1.srp-controls__count-heading span.BOLD");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public int getResultsCount() {
        try {
            WebElement countElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(resultsCountHeading)
            );
            String countText = countElement.getText().replace(",", "").trim();
            int count = Integer.parseInt(countText);
            System.out.println("[INFO] Search results count: " + count);
            return count;
        } catch (TimeoutException e) {
            System.err.println("[ERROR] Results count not found.");
        } catch (NumberFormatException e) {
            System.err.println("[ERROR] Could not parse results count.");
        }
        return 0;
    }

    private void clickFilter(By filterLocator, String filterName) {
        try {
            WebElement filter = wait.until(ExpectedConditions.elementToBeClickable(filterLocator));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", filter);
            try {
                filter.click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", filter);
            }
            System.out.println("[INFO] Applied filter: " + filterName);
        } catch (TimeoutException e) {
            System.err.println("[ERROR] Filter '" + filterName + "' not found.");
        }
    }

    public void applyConditionNewFilter() {
        By conditionNewLocator = By.xpath("//div[@id='x-refine__group__2']//span[contains(text(),'New')]");
        clickFilter(conditionNewLocator, "Condition -> New");
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = LoggerFactory.getLogger(HomePage.class);

    private final By logo = By.id("gh-logo");
    private final By searchBox = By.id("gh-ac");
    private final By searchBtn = By.id("gh-search-btn");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isAtHomePage() {
        try {
            boolean logoVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(logo)).isDisplayed();
            boolean urlCheck = driver.getCurrentUrl().contains("ebay.com");
            if (logoVisible && urlCheck) {
                logger.info("Landed on eBay home page.");
                return true;
            } else {
                logger.warn("Home page checks failed. Logo visible: {}, URL check: {}", logoVisible, urlCheck);
                return false;
            }
        } catch (Exception e) {
            logger.error("Home page verification failed.", e);
            return false;
        }
    }

    public void search(String keyword) {
        try {
            WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
            searchInput.clear();
            searchInput.sendKeys(keyword);

            WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
            searchButton.click();

            logger.info("Search executed for keyword: '{}'", keyword);
        } catch (Exception e) {
            logger.error("Search failed for keyword: '{}'", keyword, e);
            throw e;
        }
    }
}
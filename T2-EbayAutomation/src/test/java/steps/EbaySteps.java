package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.SearchResultsPage;
import factory.DriverFactory;
import utils.TestDataReader;

public class EbaySteps {

    private WebDriver driver = DriverFactory.getDriver();
    private HomePage homePage;
    private SearchResultsPage searchResultsPage;
    private TestDataReader testData = new TestDataReader("src/test/resources/testdata.json");

    @Given("I navigate to {string}")
    public void i_navigate_to(String site) {
        String url = site.equalsIgnoreCase("ebay website") ? "https://www.ebay.com/" : site;
        driver.manage().window().maximize();
        driver.get(url);

        homePage = new HomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);

        boolean atHome = homePage.isAtHomePage();
        if (!atHome) {
            throw new AssertionError("[ERROR] Not on eBay home page!");
        }
        System.out.println("[INFO] Navigated to: " + url + " | Home page verified: " + atHome);
    }

    @When("I search for search_mazda")
    public void i_search_for_search_mazda() {
        String keyword = testData.getData("search_mazda");
        homePage.search(keyword);
        System.out.println("[INFO] Searched for: " + keyword);
    }

    @Then("search results should be displayed")
    public void search_results_should_be_displayed() {
        int count = searchResultsPage.getResultsCount();
        if (count == 0) {
            throw new AssertionError("[ERROR] No search results found!");
        }
        System.out.println("[INFO] Number of search results: " + count);
    }

    @Then("I print the number of obtained search results")
    public void i_print_the_number_of_obtained_search_results() {
        int count = searchResultsPage.getResultsCount();
        System.out.println("[INFO] Obtained search results count: " + count);
    }

    @When("I apply the Condition New filter")
    public void i_apply_the_condition_new_filter() {
        searchResultsPage.applyConditionNewFilter();
    }

    @Then("I print the number of search results after applying Condition New filter")
    public void i_print_results_after_condition_new_filter() {
        int count = searchResultsPage.getResultsCount();
        System.out.println("[INFO] Search results count after applying Condition New filter: " + count);
    }
}
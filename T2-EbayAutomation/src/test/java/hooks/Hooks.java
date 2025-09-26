package hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import config.ConfigReader;
import factory.DriverFactory;
import io.cucumber.java.*;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtils;
import utils.ExtentManager;

public class Hooks {
    private static ExtentReports extent = ExtentManager.getInstance();
    private static ExtentTest scenarioLog;
    private WebDriver driver;

    @Before
    public void setUp(Scenario scenario) {
        scenarioLog = extent.createTest(scenario.getName());
        String browser = ConfigReader.getProperties().getProperty("browser");
        driver = DriverFactory.initDriver(browser);
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            String screenshotPath = ScreenshotUtils.takeScreenshot(scenario.getName());
            try {
                scenarioLog.fail("Scenario Failed: " + scenario.getName())
                        .addScreenCaptureFromPath(screenshotPath);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            scenarioLog.pass("Scenario Passed: " + scenario.getName());
        }

        if (DriverFactory.getDriver() != null) {
            DriverFactory.getDriver().quit();
        }
    }

    @AfterAll
    public static void closeReport() {
        extent.flush();
    }
}

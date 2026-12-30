package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class Hooks {

    public static WebDriver driver;

    private static final Logger logger =
            LogManager.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {

        logger.info("Starting scenario: {}", scenario.getName());

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        logger.info("Chrome browser launched successfully");

        driver.get(
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
        );

        logger.info("OrangeHRM login page opened successfully");
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            logger.error("Scenario failed: {}", scenario.getName());
        } else {
            logger.info("Scenario passed: {}", scenario.getName());
        }

        if (driver != null) {

            driver.quit();

            logger.info("Browser session closed");
        }
    }
}
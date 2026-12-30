package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hooks.Hooks;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    WebDriver driver;

    WebDriverWait wait;

    private static final Logger logger =
            LogManager.getLogger(LoginSteps.class);

    String loginURL =
            "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @Given("user is on OrangeHRM login page")
    public void user_is_on_login_page() {

        driver = Hooks.driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.name("username")
            )
        );

        logger.info("Login page loaded successfully");
    }

    @When("user enters valid username")
    public void enter_valid_username() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("username")
        )).sendKeys("Admin");

        logger.info("Valid username entered");
    }

    @When("user enters valid password")
    public void enter_valid_password() {

        driver.findElement(By.name("password")).sendKeys("admin123");

        logger.info("Valid password entered");
    }

    @When("user enters invalid username")
    public void enter_invalid_username() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.name("username")
        )).sendKeys("wronguser");

        logger.info("Invalid username entered");
    }

    @When("user enters invalid password")
    public void enter_invalid_password() {

        driver.findElement(By.name("password")).sendKeys("wrongpass");

        logger.info("Invalid password entered");
    }

    @When("user clicks the login button")
    public void click_login_button() {

        driver.findElement(
            By.xpath("//button[@type='submit']")
        ).click();

        logger.info("Login button clicked");
    }

    @Then("user should navigate to dashboard")
    public void verify_dashboard() {

        boolean dashboardDisplayed = wait.until(
            ExpectedConditions.urlContains("/dashboard/index")
        );

        Assert.assertTrue(
            dashboardDisplayed,
            "Dashboard was not displayed"
        );

        logger.info("Valid login successful - Dashboard displayed");
    }

    @Then("user should see invalid credentials error")
    public void verify_invalid_credentials() {

        WebElement errorElement = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".oxd-alert-content-text")
            )
        );

        String actualMessage = errorElement.getText().trim();

        Assert.assertEquals(
            actualMessage,
            "Invalid credentials",
            "Invalid credentials error message is incorrect"
        );

        logger.info("Invalid credentials message verified successfully");
    }

    @Then("page title should be {string}")
    public void verify_page_title(String expectedTitle) {

        String actualTitle = driver.getTitle();

        Assert.assertEquals(
            actualTitle,
            expectedTitle,
            "Page title does not match"
        );

        logger.info("Page title verified successfully");
    }
}
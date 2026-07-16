package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    public static WebDriver driver;
    public static WebDriverWait wait;

    @Given("User launches Chrome browser")
    public void user_launches_chrome_browser() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("Chrome Browser Launched");
    }

    @When("User opens OrangeHRM application")
    public void user_opens_orange_hrm_application() {

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        System.out.println("OrangeHRM Application Opened");
    }

    @When("User enters valid username")
    public void user_enters_valid_username() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")))
            .sendKeys("Admin");

        System.out.println("Username Entered");
    }

    @When("User enters valid password")
    public void user_enters_valid_password() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")))
            .sendKeys("admin123");

        System.out.println("Password Entered");
    }

    @When("User clicks Login button")
    public void user_clicks_login_button() {

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")))
            .click();

        System.out.println("Login Button Clicked");
    }

    @Then("Dashboard should be displayed")
    public void dashboard_should_be_displayed() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

        System.out.println("Login Successful - Dashboard Displayed");
    }
}
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrangeHRMTest {

    public static void main(String[] args) {

        // Open Chrome
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Create explicit wait - waits up to 30 seconds
        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(30)
        );

        try {

            // Open OrangeHRM
            driver.get("https://opensource-demo.orangehrmlive.com/");

            // Wait until Username field is visible
            By username = By.name("username");

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(username)
            );

            // Enter Username
            driver.findElement(username).sendKeys("Admin");

            // Wait for Password field
            By password = By.name("password");

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(password)
            );

            // Enter Password
            driver.findElement(password).sendKeys("admin123");

            // Wait for Login button
            By loginButton = By.cssSelector("button[type='submit']");

            wait.until(
                    ExpectedConditions.elementToBeClickable(loginButton)
            );

            // Click Login
            driver.findElement(loginButton).click();

            // Wait for dashboard URL
            wait.until(
                    ExpectedConditions.urlContains("/dashboard")
            );

            System.out.println("Login Successful!");
            System.out.println("Page Title: " + driver.getTitle());

            // Keep browser open for 5 seconds
            Thread.sleep(5000);

        } catch (Exception e) {

            System.out.println("Test Failed!");
            e.printStackTrace();

        } finally {

            // Close browser
            driver.quit();
        }
    }
}
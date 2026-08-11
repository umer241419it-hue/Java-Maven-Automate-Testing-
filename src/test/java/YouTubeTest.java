import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTubeTest {

    public static void main(String[] args) throws InterruptedException {

        // Start Chrome
        WebDriver driver = new ChromeDriver();

        // Open YouTube
        driver.get("https://www.youtube.com/");

        // Maximize browser
        driver.manage().window().maximize();

        // Wait for 30 seconds
        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTest {
    public static void main(String[] args) {
        // 1. Initialize the Chrome Browser Driver
        WebDriver driver = new ChromeDriver();
        
        try {
            // 2. Open the website
            driver.get("https://google.com");
            driver.manage().window().maximize();
            
            // 3. Find the search search box using its name attribute 'q'
            WebElement searchBox = driver.findElement(By.name("q"));
            
            // 4. Type the search keyword and hit Enter
            searchBox.sendKeys("Software Testing");
            searchBox.submit();
            
            // 5. Verify if the page title contains the keyword (Simple Validation)
            String pageTitle = driver.getTitle();
            if (pageTitle.contains("Software Testing")) {
                System.out.println("Test Passed: Title matches!");
            } else {
                System.out.println("Test Failed: Title mismatch.");
            }
            
        } catch (Exception e) {
            System.out.println("An error occurred during testing: " + e.getMessage());
        } finally {
            // 6. Close the browser window completely
            driver.quit();
        }
    }
}

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Login {
    // XPath for login username field
    private static final String LOGIN_USERNAME_XPATH = "//*[@id=\"loginUserName\"]";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://test-ar.grouprm.net/");
        System.out.println("Title: " + driver.getTitle());
        
        // Locate and interact with login username field
        WebElement usernameField = driver.findElement(By.xpath(LOGIN_USERNAME_XPATH));
        usernameField.sendKeys("sriadmin@infi.net");
        
        driver.quit();
    }
}

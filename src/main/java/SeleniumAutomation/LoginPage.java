package SeleniumAutomation;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.JavascriptExecutor;

public class LoginPage extends BaseClass {

    public void searchProduct() {

        driver.findElement(By.xpath("//input[@id='search']"))
              .sendKeys("tshirts" + Keys.ENTER);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500)");
    }
}

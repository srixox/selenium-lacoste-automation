import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demo {

    public static void main(String[] args) {

         WebDriver driver=new ChromeDriver();

    driver.get("https://www.lacoste.in/");
    driver.manage().window().maximize();

    // xpath with single attribute

    driver.findElement(By.xpath("//input[@id='search']")).sendKeys("tshirts"+Keys.ENTER);

    JavascriptExecutor js = (JavascriptExecutor) driver; 
    
    js.executeScript("window.scrollBy(0, 500)");

    driver.findElement(By.xpath("//a[@href='https://www.lacoste.in/original-l1212-polo-shirt-l1212-ttf.html']")).click();

     JavascriptExecutor as = (JavascriptExecutor) driver; 
    
    as.executeScript("window.scrollBy(0, 50)");

    driver.findElement(By.xpath("//div[@aria-label='2 - XS']")).click();
   // driver.findElement(By.xpath("//input[@name='pincode']")).sendKeys("607002");
   // driver.findElement(By.xpath("//input[@type='button']")).click();
    driver.findElement(By.xpath("//button[@title='Add to Cart']")).click();
     
    }
}
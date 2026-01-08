package SeleniumAutomation;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

public class ProductPage extends BaseClass {

    public void selectProductAndAddToCart() {

        driver.findElement(By.xpath(
            "//a[@href='https://www.lacoste.in/original-l1212-polo-shirt-l1212-ttf.html']"))
            .click();


            String pricetext = driver.findElement(By.xpath("//span[@class='price']")).getText();

            int price = 448;

          if (price == 4485) {

            System.out.println("Price matched. Adding to cart.");

            driver.findElement(By.xpath("//div[@aria-label='2 - XS']")).click();
            driver.findElement(By.xpath("//button[@title='Add to Cart']")).click();

        } else {

            System.out.println("Price NOT matched. Product not added to cart.");
        }
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 50)");

        driver.findElement(By.xpath("//div[@aria-label='2 - XS']")).click();
        driver.findElement(By.xpath("//button[@title='Add to Cart']")).click();

         
            
        }
    }


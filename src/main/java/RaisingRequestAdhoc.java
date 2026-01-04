import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class RaisingRequestAdhoc {
    
    public static void main(String[] args) {
        try {
            // Step 1: Call Login to authenticate 
            System.out.println("Step 1: Logging in...");
            Login.main(new String[]{});
            
            // Step 2: Get the shared driver from Login class
            WebDriver driver = Login.driver;
            Thread.sleep(3000);
            
            // Step 3: Click on "New booking" menu (try multiple selectors)
            System.out.println("Step 2: Clicking on New booking menu...");

            // ensure any cookie overlay is removed via JS fallback before clicking
            try {
                if (driver instanceof JavascriptExecutor) {
                    ((JavascriptExecutor) driver).executeScript("var b=document.getElementById('policyBtn'); if(b){try{b.click();}catch(e){} } var f=document.querySelector('.footer-cookie'); if(f){f.remove();}");
                    System.out.println("Run JS cookie overlay cleanup before clicking menu");
                }
            } catch (Exception jsClean) {
                // ignore cleanup failures
            }

            WebElement newBookingButton = null;
            try {
                newBookingButton = driver.findElement(By.id("newbookingMenu"));
            } catch (Exception e1) {
                try {
                    newBookingButton = driver.findElement(By.xpath("//a[contains(normalize-space(),'New booking')]"));
                } catch (Exception e2) {
                    try {
                        newBookingButton = driver.findElement(By.cssSelector("a.nav-link.dropdown-toggle[aria-expanded]"));
                    } catch (Exception e3) {
                        System.out.println("New booking menu not found. Page title: " + driver.getTitle());
                        System.out.println("Current URL: " + driver.getCurrentUrl());
                        throw new RuntimeException("Unable to find New booking menu");
                    }
                }
            }
            newBookingButton.click();
            Thread.sleep(1000);
            
            // Step 4: Click on "Adhoc group request" option (try multiple selectors)
            System.out.println("Step 3: Clicking on Adhoc group request...");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement adhocOption = null;
            try {
                // try exact link text via XPath
                adhocOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Adhoc group request']")));
            } catch (Exception e1) {
                try {
                    // try list item class
                    adhocOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(@class,'adhocRequest')]//a")));
                } catch (Exception e2) {
                    try {
                        // try the generated dropdown id + class selector
                        adhocOption = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#ext-gen1414 li.adhocRequest a")));
                    } catch (Exception e3) {
                        System.out.println("Adhoc option not found by any selector. Page title: " + driver.getTitle());
                        System.out.println("Current URL: " + driver.getCurrentUrl());
                        System.out.println("Page source length: " + driver.getPageSource().length());
                        throw new RuntimeException("Unable to find Adhoc group request menu item");
                    }
                }
            }
            adhocOption.click();
            Thread.sleep(2000);
            
            // Step 5: Form is loaded - ready for filling
            System.out.println("Step 4: Adhoc request form is ready!");
            System.out.println("Form loaded successfully. Ready to fill request details.");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close the browser when done
            if (Login.driver != null) {
                Login.driver.quit();
            }
        }
    }
}

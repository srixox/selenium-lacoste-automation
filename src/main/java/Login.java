import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.time.Duration;

public class Login {
    // XPath for login username field
    private static final String LOGIN_USERNAME_XPATH = "/html/body/div[4]/div/div/div[1]/div[2]/div/form[1]/div[1]/div[2]/input";
    private static final String LOGIN_PASSWORD_XPATH = "//*[@id='loginUserPassword']";
    private static final String LOGIN_BUTTON_XPATH = "//*[@id='login']";
    
    // Static driver instance - can be shared across classes
    public static WebDriver driver;
    
    // Load credentials from properties file
    private static String loadCredential(String key) {
        Properties properties = new Properties();
        try (InputStream input = Login.class.getClassLoader().getResourceAsStream("credentials.properties")) {
            if (input == null) {
                System.out.println("Sorry, unable to find credentials.properties");
                return null;
            }
            properties.load(input);
            return properties.getProperty(key);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }


    public static void main(String[] args) {
        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        try {
            driver.get("https://test-ar.grouprm.net/");
            System.out.println("Title: " + driver.getTitle());
            System.out.println("Page loaded. Waiting for login form elements...");
            
            // Add a general wait for page to fully load
            Thread.sleep(2000);

            // Try dismissing cookie consent (click "Got it") and remove overlay as JS fallback
            try {
                WebElement cookieBtn = driver.findElement(By.id("policyBtn"));
                if (cookieBtn != null && cookieBtn.isDisplayed()) {
                    try { cookieBtn.click(); } catch (Exception ignored) {}
                    System.out.println("Clicked cookie 'Got it' button (via element)");
                }
            } catch (Exception ignored) {
                // element not found - will try JS fallback
            }
            try {
                if (driver instanceof JavascriptExecutor) {
                    ((JavascriptExecutor) driver).executeScript("var b=document.getElementById('policyBtn'); if(b){try{b.click();}catch(e){} } var f=document.querySelector('.footer-cookie'); if(f){f.remove();}");
                    System.out.println("Cookie overlay JS fallback executed");
                }
            } catch (Exception jsEx) {
                // ignore JS fallback errors
            }

            // Load credentials from properties file
            String username = loadCredential("login.username");
            String password = loadCredential("login.password");
            
            if (username == null || password == null) {
                System.out.println("Error: Credentials not found in properties file");
                return;
            }
            
            try {
                // Wait for username field to be visible and interact with it. Try multiple selectors if needed.
                System.out.println("Locating username field...");
                WebElement usernameField = null;
                try {
                    usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(LOGIN_USERNAME_XPATH)));
                } catch (Exception ex1) {
                    try {
                        usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Email id']")));
                    } catch (Exception ex2) {
                        try {
                            usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='email']")));
                        } catch (Exception ex3) {
                            System.out.println("Username field not found by known selectors");
                        }
                    }
                }

                if (usernameField == null) {
                    throw new org.openqa.selenium.TimeoutException("Username field not found");
                }
                usernameField.sendKeys(username);
                System.out.println("Username entered successfully");

                // Wait for password field and enter password (fallback to generic password input)
                System.out.println("Locating password field...");
                WebElement passwordField = null;
                try {
                    passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(LOGIN_PASSWORD_XPATH)));
                } catch (Exception p1) {
                    try {
                        passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='password']")));
                    } catch (Exception p2) {
                        System.out.println("Password field not found by known selectors");
                        // Diagnostic: list input elements and their key attributes to help identify the field
                        try {
                            java.util.List<WebElement> inputs = driver.findElements(By.tagName("input"));
                            System.out.println("Found " + inputs.size() + " input elements. Showing first 30:");
                            int limit = Math.min(inputs.size(), 30);
                            for (int i = 0; i < limit; i++) {
                                WebElement el = inputs.get(i);
                                String type = "";
                                String id = "";
                                String name = "";
                                String placeholder = "";
                                try { type = el.getAttribute("type"); } catch (Exception ignored) {}
                                try { id = el.getAttribute("id"); } catch (Exception ignored) {}
                                try { name = el.getAttribute("name"); } catch (Exception ignored) {}
                                try { placeholder = el.getAttribute("placeholder"); } catch (Exception ignored) {}
                                System.out.println(String.format("input[%d]: type='%s' id='%s' name='%s' placeholder='%s'", i, type, id, name, placeholder));
                            }
                        } catch (Exception diagEx) {
                            System.out.println("Failed to collect diagnostic input info: " + diagEx.getMessage());
                        }
                    }
                }
                if (passwordField == null) {
                    throw new org.openqa.selenium.TimeoutException("Password field not found");
                }
                passwordField.sendKeys(password);
                System.out.println("Password entered successfully");

                // Wait for login button and click
                System.out.println("Locating login button...");
                WebElement loginButton = null;
                try {
                    loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(LOGIN_BUTTON_XPATH)));
                } catch (Exception b1) {
                    try {
                        loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
                    } catch (Exception b2) {
                        System.out.println("Login button not found by known selectors");
                    }
                }
                if (loginButton == null) {
                    throw new org.openqa.selenium.TimeoutException("Login button not found");
                }
                loginButton.click();
                System.out.println("Login button clicked successfully");
                
                // Wait a few seconds to see the result
                Thread.sleep(3000);
                System.out.println("Login process completed. Final URL: " + driver.getCurrentUrl());
                System.out.println("Driver is ready for next operations");
                
            } catch (org.openqa.selenium.TimeoutException e) {
                System.out.println("ERROR: Element not found within timeout period");
                System.out.println("Current page title: " + driver.getTitle());
                System.out.println("Current URL: " + driver.getCurrentUrl());
                System.out.println("Page source length: " + driver.getPageSource().length());
                e.printStackTrace();
            }
            
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
        // Note: Do NOT close driver here - it's used by other classes
    }
}

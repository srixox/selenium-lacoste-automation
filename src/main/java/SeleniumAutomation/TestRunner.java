package SeleniumAutomation;
public class TestRunner {

    public static void main(String[] args) {

        LoginPage login = new LoginPage();
        login.launchBrowser();
        login.searchProduct();

        ProductPage product = new ProductPage();
        product.driver = login.driver;  // share same driver
        product.selectProductAndAddToCart();

        login.closeBrowser();
    }
}

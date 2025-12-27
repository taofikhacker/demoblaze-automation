package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Page Object for DemoBlaze Shopping Cart Page
 */
public class CartPage extends BasePage {

    // Locators
    private By cartTitle = By.xpath("//h2[text()='Products']");
    private By cartItems = By.cssSelector("#tbodyid tr");
    private By deleteButtons = By.xpath("//a[text()='Delete']");
    private By totalPrice = By.id("totalp");
    private By placeOrderButton = By.xpath("//button[text()='Place Order']");
    private By homeLink = By.xpath("//a[text()='Home ']");

    // Item details
    private By itemTitles = By.xpath("//td[2]");
    private By itemPrices = By.xpath("//td[3]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Action methods
    public CheckoutPage clickPlaceOrder() {
        click(placeOrderButton);
        sleep(500); // Wait for modal
        return new CheckoutPage(driver);
    }

    public void deleteFirstItem() {
        click(By.xpath("(//a[text()='Delete'])[1]"));
        sleep(1000); // Wait for item to be removed
    }

    public void deleteItemByName(String productName) {
        By deleteLocator = By.xpath("//td[text()='" + productName + "']/following-sibling::td/a");
        click(deleteLocator);
        sleep(1000);
    }

    public HomePage clickHome() {
        click(homeLink);
        return new HomePage(driver);
    }

    // Get cart information
    public int getCartItemCount() {
        List<WebElement> items = driver.findElements(cartItems);
        return items.size();
    }

    public String getTotalPrice() {
        return getText(totalPrice);
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(cartItems);
    }

    public boolean isProductInCart(String productName) {
        By productLocator = By.xpath("//td[text()='" + productName + "']");
        return isElementPresent(productLocator);
    }

    // Verification methods
    public boolean isCartEmpty() {
        return getCartItemCount() == 0;
    }

    public boolean isPlaceOrderButtonVisible() {
        return isElementVisible(placeOrderButton);
    }

    public boolean isPlaceOrderButtonEnabled() {
        try {
            WebElement button = driver.findElement(placeOrderButton);
            return button.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTotalPriceVisible() {
        return isElementVisible(totalPrice);
    }

    // Calculate expected total
    public int calculateExpectedTotal() {
        List<WebElement> prices = driver.findElements(itemPrices);
        int total = 0;

        for (WebElement price : prices) {
            String priceText = price.getText().trim();
            total += Integer.parseInt(priceText);
        }

        return total;
    }

    public boolean verifyTotalPrice() {
        int expected = calculateExpectedTotal();
        int actual = Integer.parseInt(getTotalPrice());
        return expected == actual;
    }
}
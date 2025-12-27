package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for DemoBlaze Product Detail Page
 */
public class ProductPage extends BasePage {

    // Locators
    private By productName = By.cssSelector(".name");
    private By productPrice = By.cssSelector(".price-container");
    private By productDescription = By.xpath("//div[@id='more-information']/p");
    private By productImage = By.cssSelector(".item.active img");
    private By addToCartButton = By.xpath("//a[@onclick='addToCart(1)' or @onclick='addToCart(2)' or contains(@onclick,'addToCart')]");
    private By homeLink = By.xpath("//a[text()='Home ']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // Action methods
    public String clickAddToCart() {
        click(addToCartButton);
        sleep(1000); // Wait for alert

        String alertText = getAlertText();
        acceptAlert();
        return alertText;
    }

    public boolean addToCartWithValidation() {
        click(addToCartButton);
        sleep(1000);

        String alertText = getAlertText();
        acceptAlert();

        return alertText.contains("Product added");
    }

    public HomePage clickHome() {
        click(homeLink);
        return new HomePage(driver);
    }

    // Get product information
    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        String priceText = getText(productPrice);
        // Extract price from text like "$790 *includes tax"
        return priceText.split(" ")[0].replace("$", "").trim();
    }

    public String getProductDescription() {
        return getText(productDescription);
    }

    // Verification methods
    public boolean isProductNameVisible() {
        return isElementVisible(productName);
    }

    public boolean isProductPriceVisible() {
        return isElementVisible(productPrice);
    }

    public boolean isProductDescriptionVisible() {
        return isElementVisible(productDescription);
    }

    public boolean isAddToCartButtonVisible() {
        return isElementVisible(addToCartButton);
    }

    public boolean isProductImageVisible() {
        return isElementVisible(productImage);
    }
}
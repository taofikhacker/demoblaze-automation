package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * Page Object for DemoBlaze Home Page
 */
public class HomePage extends BasePage {

    // Locators
    private By homeLink = By.xpath("//a[@class='nav-link' and text()='Home ']");
    private By loginLink = By.id("login2");
    private By signUpLink = By.id("signin2");
    private By cartLink = By.id("cartur");
    private By logoutLink = By.id("logout2");
    private By welcomeUser = By.id("nameofuser");

    // Categories
    private By phonesCategory = By.xpath("//a[text()='Phones']");
    private By laptopsCategory = By.xpath("//a[text()='Laptops']");
    private By monitorsCategory = By.xpath("//a[text()='Monitors']");

    // Products
    private By productLinks = By.cssSelector(".card-title a");
    private By productCards = By.className("card");

    // Carousel
    private By nextCarousel = By.className("carousel-control-next");
    private By prevCarousel = By.className("carousel-control-prev");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Navigation methods
    public void clickHome() {
        click(homeLink);
    }

    public LoginPage clickLogin() {
        click(loginLink);
        sleep(500); // Wait for modal to appear
        return new LoginPage(driver);
    }

    public SignUpPage clickSignUp() {
        click(signUpLink);
        sleep(500); // Wait for modal to appear
        return new SignUpPage(driver);
    }

    public CartPage clickCart() {
        click(cartLink);
        return new CartPage(driver);
    }

    public void clickLogout() {
        click(logoutLink);
        sleep(500);
    }

    // 🔥 Getter tambahan untuk logout pakai JavascriptExecutor
    public WebElement getLogoutButton() {
        return driver.findElement(logoutLink);
    }

    // Category methods
    public void selectPhonesCategory() {
        click(phonesCategory);
        sleep(1000); // Wait for products to load
    }

    public void selectLaptopsCategory() {
        click(laptopsCategory);
        sleep(1000);
    }

    public void selectMonitorsCategory() {
        click(monitorsCategory);
        sleep(1000);
    }

    // Product methods
    public ProductPage selectProduct(String productName) {
        By productLocator = By.xpath("//a[text()='" + productName + "']");
        click(productLocator);
        return new ProductPage(driver);
    }

    public ProductPage selectProductByIndex(int index) {
        List<WebElement> products = driver.findElements(productLinks);
        if (index < products.size()) {
            products.get(index).click();
            return new ProductPage(driver);
        }
        throw new RuntimeException("Product index out of bounds");
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    // Verification methods
    public boolean isLoggedIn() {
        return isElementVisible(welcomeUser);
    }

    public String getWelcomeUserText() {
        return getText(welcomeUser);
    }

    public boolean isLoginLinkVisible() {
        return isElementVisible(loginLink);
    }

    public boolean isSignUpLinkVisible() {
        return isElementVisible(signUpLink);
    }

    public boolean isLogoutLinkVisible() {
        return isElementVisible(logoutLink);
    }

    // Carousel methods
    public void clickNextCarousel() {
        click(nextCarousel);
    }

    public void clickPrevCarousel() {
        click(prevCarousel);
    }
}

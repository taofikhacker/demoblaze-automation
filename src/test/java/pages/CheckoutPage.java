package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for DemoBlaze Checkout Modal
 */
public class CheckoutPage extends BasePage {

    // Locators
    private By orderModal = By.id("orderModal");
    private By nameField = By.id("name");
    private By countryField = By.id("country");
    private By cityField = By.id("city");
    private By creditCardField = By.id("card");
    private By monthField = By.id("month");
    private By yearField = By.id("year");
    private By purchaseButton = By.xpath("//button[text()='Purchase']");
    private By closeButton = By.xpath("//div[@id='orderModal']//button[@class='close']");

    // Confirmation
    private By confirmationModal = By.className("sweet-alert");
    private By confirmationMessage = By.cssSelector(".sweet-alert h2");
    private By confirmationDetails = By.cssSelector(".sweet-alert .lead");
    private By okButton = By.cssSelector(".sweet-alert .confirm");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // Action methods
    public void enterName(String name) {
        sendKeys(nameField, name);
    }

    public void enterCountry(String country) {
        sendKeys(countryField, country);
    }

    public void enterCity(String city) {
        sendKeys(cityField, city);
    }

    public void enterCreditCard(String cardNumber) {
        sendKeys(creditCardField, cardNumber);
    }

    public void enterMonth(String month) {
        sendKeys(monthField, month);
    }

    public void enterYear(String year) {
        sendKeys(yearField, year);
    }

    public void clickPurchase() {
        click(purchaseButton);
        sleep(1000); // Wait for confirmation
    }

    public void clickClose() {
        click(closeButton);
    }

    public void clickOkConfirmation() {
        click(okButton);
        sleep(500);
    }

    // Combined actions - Complete checkout
    public String completeCheckout(String name, String country, String city,
                                   String creditCard, String month, String year) {
        enterName(name);
        enterCountry(country);
        enterCity(city);
        enterCreditCard(creditCard);
        enterMonth(month);
        enterYear(year);
        clickPurchase();

        sleep(1000);
        String confirmationText = getConfirmationMessage();
        return confirmationText;
    }

    public HomePage completeCheckoutAndReturn(String name, String country, String city,
                                              String creditCard, String month, String year) {
        completeCheckout(name, country, city, creditCard, month, year);
        clickOkConfirmation();
        return new HomePage(driver);
    }

    // Get information
    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public String getConfirmationDetails() {
        return getText(confirmationDetails);
    }

    // Verification methods
    public boolean isOrderModalVisible() {
        return isElementVisible(orderModal);
    }

    public boolean isConfirmationModalVisible() {
        return isElementVisible(confirmationModal);
    }

    public boolean isPurchaseButtonVisible() {
        return isElementVisible(purchaseButton);
    }

    public boolean verifyCheckoutSuccess() {
        return isConfirmationModalVisible() &&
                getConfirmationMessage().contains("Thank you for your purchase!");
    }
}
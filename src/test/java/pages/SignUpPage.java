package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for DemoBlaze Sign Up Modal
 */
public class SignUpPage extends BasePage {

    // Locators
    private By signUpModal = By.id("signInModal");
    private By usernameField = By.id("sign-username");
    private By passwordField = By.id("sign-password");
    private By signUpButton = By.xpath("//button[@onclick='register()']");
    private By closeButton = By.xpath("//div[@id='signInModal']//button[@class='close']");
    private By modalTitle = By.xpath("//div[@id='signInModal']//h5[@class='modal-title']");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    // Action methods
    public void enterUsername(String username) {
        sendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }

    public void clickSignUpButton() {
        click(signUpButton);
        sleep(1000); // Wait for alert
    }

    public void clickClose() {
        click(closeButton);
    }

    // Combined actions
    public String signUp(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSignUpButton();

        // Get alert message
        String alertText = getAlertText();
        acceptAlert();
        return alertText;
    }

    public boolean signUpWithValidation(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickSignUpButton();

        String alertText = getAlertText();
        acceptAlert();

        // Check if sign up was successful
        return alertText.contains("Sign up successful");
    }

    // Verification methods
    public boolean isSignUpModalVisible() {
        return isElementVisible(signUpModal);
    }

    public String getModalTitle() {
        return getText(modalTitle);
    }

    public boolean isUsernameFieldVisible() {
        return isElementVisible(usernameField);
    }

    public boolean isPasswordFieldVisible() {
        return isElementVisible(passwordField);
    }

    public boolean isSignUpButtonVisible() {
        return isElementVisible(signUpButton);
    }
}
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for DemoBlaze Login Modal
 */
public class LoginPage extends BasePage {

    // Locators
    private By loginModal = By.id("logInModal");
    private By usernameField = By.id("loginusername");
    private By passwordField = By.id("loginpassword");
    private By loginButton = By.xpath("//button[@onclick='logIn()']");
    private By closeButton = By.xpath("//div[@id='logInModal']//button[@class='close']");
    private By modalTitle = By.xpath("//div[@id='logInModal']//h5[@class='modal-title']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ================= ACTION METHODS =================

    public void enterUsername(String username) {
        if (username == null) return; // ⛔ PENTING: cegah IllegalArgumentException
        sendKeys(usernameField, username);
    }

    public void enterPassword(String password) {
        if (password == null) return; // ⛔ PENTING
        sendKeys(passwordField, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void clickClose() {
        click(closeButton);
    }

    // ================= MAIN LOGIN =================

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
        sleep(1200); // tunggu alert / login selesai
    }

    // ================= ALERT HANDLING (FIXED) =================

    public boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public String getAlertMessageIfPresent() {
        try {
            return driver.switchTo().alert().getText();
        } catch (NoAlertPresentException e) {
            return null;
        }
    }

    public void acceptAlertIfPresent() {
        try {
            driver.switchTo().alert().accept();
        } catch (NoAlertPresentException ignored) {
        }
    }

    // ================= VERIFICATION =================

    public boolean isLoginModalVisible() {
        return isElementVisible(loginModal);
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

    public boolean isLoginButtonVisible() {
        return isElementVisible(loginButton);
    }
}

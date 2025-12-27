package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base Page class containing common methods for all page objects
 */
public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /* =========================
       WAIT METHODS (INTERNAL)
       ========================= */
    protected WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitForAlertPresent() {
        wait.until(ExpectedConditions.alertIsPresent());
    }

    /* =========================
       ACTION METHODS (PUBLIC)
       ========================= */
    public void click(By locator) {
        waitForElementClickable(locator).click();
    }

    public void clickWithWait(By locator, int milliseconds) {
        click(locator);
        sleep(milliseconds);
    }

    public void sendKeys(By locator, String text) {
        WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return waitForElementVisible(locator).getText();
    }

    /* =========================
       ALERT METHODS (PUBLIC – FIX ERROR)
       ========================= */
    public String getAlertText() {
        waitForAlertPresent();
        return driver.switchTo().alert().getText();
    }

    public void acceptAlert() {
        waitForAlertPresent();
        driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        waitForAlertPresent();
        driver.switchTo().alert().dismiss();
    }

    /* =========================
       CHECK METHODS
       ========================= */
    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /* =========================
       UTILITY METHODS
       ========================= */
    public void navigateTo(String url) {
        driver.get(url);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

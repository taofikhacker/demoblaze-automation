package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;

import java.time.Duration;

import static org.assertj.core.api.Assertions.*;

/**
 * End-to-End Test - Complete user journey from sign up to checkout
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class E2ETest extends BaseTest {

    private SignUpPage signUpPage;
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    private WebDriverWait wait;

    @BeforeEach
    public void setUpTest() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    @Order(1)
    @DisplayName("E2E: Complete Purchase Flow - Guest User")
    public void testCompletePurchaseFlowAsGuest() {

        homePage.selectPhonesCategory();
        sleep(1000);

        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);

        String productName = productPage.getProductName();
        assertThat(productPage.addToCartWithValidation()).isTrue();

        cartPage = homePage.clickCart();
        sleep(2000);

        assertThat(cartPage.isProductInCart(productName)).isTrue();

        checkoutPage = cartPage.clickPlaceOrder();
        sleep(1000);

        String confirmation = checkoutPage.completeCheckout(
                "John Doe",
                "USA",
                "New York",
                "1234567890123456",
                "12",
                "2025"
        );

        assertThat(confirmation).containsIgnoringCase("thank you");
    }

    @Test
    @Order(2)
    @DisplayName("E2E: Complete Purchase Flow - Registered User")
    public void testCompletePurchaseFlowAsRegisteredUser() {

        String username = "e2euser_" + System.currentTimeMillis();
        String password = "testpass123";

        // Sign up
        signUpPage = homePage.clickSignUp();
        assertThat(signUpPage.signUp(username, password))
                .containsIgnoringCase("successful");

        sleep(1000);

        // Login
        loginPage = homePage.clickLogin();
        loginPage.login(username, password);
        sleep(2000);

        // Tunggu welcome text muncul
        wait.until(driver -> homePage.isLoggedIn());

        assertThat(homePage.isLoggedIn())
                .as("User should be logged in")
                .isTrue();

        // Browse laptops
        homePage.selectLaptopsCategory();
        sleep(1000);

        productPage = homePage.selectProductByIndex(0);
        productPage.addToCartWithValidation();

        homePage = productPage.clickHome();
        sleep(1000);

        homePage.selectLaptopsCategory();
        sleep(1000);

        productPage = homePage.selectProductByIndex(1);
        productPage.addToCartWithValidation();

        // Cart
        cartPage = homePage.clickCart();
        sleep(2000);

        assertThat(cartPage.getCartItemCount())
                .as("Cart should contain items")
                .isGreaterThanOrEqualTo(1);

        checkoutPage = cartPage.clickPlaceOrder();
        sleep(1000);

        checkoutPage.completeCheckout(
                username,
                "Indonesia",
                "Jakarta",
                "9876543210987654",
                "06",
                "2026"
        );

        // Logout pakai JavascriptExecutor
        WebElement logoutBtn = homePage.getLogoutButton();
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutBtn);
        sleep(1000);

        // Tunggu login link muncul lagi
        wait.until(driver -> homePage.isLoginLinkVisible());
        assertThat(homePage.isLoginLinkVisible()).isTrue();
    }

    @Test
    @Order(3)
    @DisplayName("E2E: Browse Different Categories and Add to Cart")
    public void testBrowseMultipleCategoriesAndAddToCart() {

        // Phones
        homePage.selectPhonesCategory();
        sleep(1000);
        productPage = homePage.selectProductByIndex(0);
        productPage.addToCartWithValidation();

        // Laptops
        homePage = productPage.clickHome();
        sleep(1000);
        homePage.selectLaptopsCategory();
        sleep(1000);
        productPage = homePage.selectProductByIndex(0);
        productPage.addToCartWithValidation();

        // Monitors
        homePage = productPage.clickHome();
        sleep(1000);
        homePage.selectMonitorsCategory();
        sleep(1000);
        productPage = homePage.selectProductByIndex(0);
        productPage.addToCartWithValidation();

        // Verify cart
        cartPage = homePage.clickCart();
        sleep(2000);

        assertThat(cartPage.getCartItemCount())
                .as("Cart should contain items from multiple categories")
                .isGreaterThanOrEqualTo(2);
    }

    @Test
    @Order(4)
    @DisplayName("E2E: Failed Login Recovery")
    public void testFailedLoginRecovery() {

        // Bersihkan session supaya login gagal konsisten
        driver.manage().deleteAllCookies();
        driver.navigate().refresh();

        // Failed login
        loginPage = homePage.clickLogin();
        loginPage.login("wronguser", "wrongpass");
        sleep(1000);

        String alert = loginPage.getAlertText();
        loginPage.acceptAlert();
        assertThat(alert).isNotEmpty();

        // Tutup modal login
        loginPage.clickClose();
        sleep(500);

        // Sign up baru
        String username = "recover_" + System.currentTimeMillis();
        signUpPage = homePage.clickSignUp();
        assertThat(signUpPage.signUp(username, "newpass123"))
                .containsIgnoringCase("successful");

        // Login lagi
        loginPage = homePage.clickLogin();
        loginPage.login(username, "newpass123");

        // Tunggu sampai welcome text muncul (login berhasil)
        wait.until(driver -> homePage.isLoggedIn());

        // Assertion fix
        assertThat(homePage.isLoggedIn())
                .as("User should be logged in")
                .isTrue();
    }
}

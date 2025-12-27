package tests;

import org.junit.jupiter.api.*;
import pages.ProductPage;
import pages.CartPage;
import static org.assertj.core.api.Assertions.*;

/**
 * Test class for Shopping Cart functionality
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CartTest extends BaseTest {

    private ProductPage productPage;
    private CartPage cartPage;

    @Test
    @Order(1)
    @DisplayName("View Empty Cart")
    public void testViewEmptyCart() {
        System.out.println("TEST: View Empty Cart");

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(1000);

        // Verify cart page is loaded
        assertThat(driver.getCurrentUrl())
                .as("Should be on cart page")
                .contains("cart.html");

        System.out.println("✓ Cart page loaded successfully");
    }

    @Test
    @Order(2)
    @DisplayName("Add Product and View in Cart")
    public void testAddProductAndViewInCart() {
        System.out.println("TEST: Add Product and View in Cart");

        // Add product to cart
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);

        String productName = productPage.getProductName();
        productPage.addToCartWithValidation();

        sleep(1000);

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        // Verify product is in cart
        assertThat(cartPage.isProductInCart(productName))
                .as("Product should be in cart")
                .isTrue();

        assertThat(cartPage.getCartItemCount())
                .as("Cart should have 1 item")
                .isGreaterThan(0);

        System.out.println("✓ Product visible in cart: " + productName);
    }

    @Test
    @Order(3)
    @DisplayName("Add Multiple Products to Cart")
    public void testAddMultipleProductsToCart() {
        System.out.println("TEST: Add Multiple Products to Cart");

        // Add first product
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        productPage.addToCartWithValidation();

        homePage = productPage.clickHome();
        sleep(1000);

        // Add second product
        productPage = homePage.selectProduct("Nokia lumia 1520");
        sleep(1000);
        productPage.addToCartWithValidation();

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        // Verify multiple items
        int itemCount = cartPage.getCartItemCount();
        assertThat(itemCount)
                .as("Cart should have 2 items")
                .isEqualTo(2);

        System.out.println("✓ Multiple products added to cart: " + itemCount + " items");
    }

    @Test
    @Order(4)
    @DisplayName("Verify Cart Total Price")
    public void testVerifyCartTotalPrice() {
        System.out.println("TEST: Verify Cart Total Price");

        // Add products
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        productPage.addToCartWithValidation();

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        // Verify total price is displayed
        assertThat(cartPage.isTotalPriceVisible())
                .as("Total price should be visible")
                .isTrue();

        String totalPrice = cartPage.getTotalPrice();
        assertThat(totalPrice)
                .as("Total price should not be empty")
                .isNotEmpty();

        // Verify calculation
        boolean isPriceCorrect = cartPage.verifyTotalPrice();
        assertThat(isPriceCorrect)
                .as("Total price calculation should be correct")
                .isTrue();

        System.out.println("✓ Total price displayed: $" + totalPrice);
    }

    @Test
    @Order(5)
    @DisplayName("Delete Product from Cart")
    public void testDeleteProductFromCart() {
        System.out.println("TEST: Delete Product from Cart");

        // Add product
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        String productName = productPage.getProductName();
        productPage.addToCartWithValidation();

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        int initialCount = cartPage.getCartItemCount();

        // Delete product
        cartPage.deleteItemByName(productName);
        sleep(1000);

        // Verify product removed
        int finalCount = cartPage.getCartItemCount();
        assertThat(finalCount)
                .as("Cart item count should decrease")
                .isLessThan(initialCount);

        System.out.println("✓ Product deleted from cart");
        System.out.println("  - Initial count: " + initialCount);
        System.out.println("  - Final count: " + finalCount);
    }

    @Test
    @Order(6)
    @DisplayName("Place Order Button is Visible")
    public void testPlaceOrderButtonVisible() {
        System.out.println("TEST: Place Order Button is Visible");

        // Add product
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        productPage.addToCartWithValidation();

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        // Verify Place Order button
        assertThat(cartPage.isPlaceOrderButtonVisible())
                .as("Place Order button should be visible")
                .isTrue();

        System.out.println("✓ Place Order button is visible");
    }

    @Test
    @Order(7)
    @DisplayName("Navigate from Cart to Home")
    public void testNavigateCartToHome() {
        System.out.println("TEST: Navigate from Cart to Home");

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(1000);

        // Go back to home
        homePage = cartPage.clickHome();
        sleep(1000);

        // Verify on home page
        assertThat(homePage.getProductCount())
                .as("Should be back on home page")
                .isGreaterThan(0);

        System.out.println("✓ Successfully navigated from cart to home");
    }

    @Test
    @Order(8)
    @DisplayName("Add Same Product Multiple Times")
    public void testAddSameProductMultipleTimes() {
        System.out.println("TEST: Add Same Product Multiple Times");

        String productName = "Samsung galaxy s6";

        // Add product first time
        productPage = homePage.selectProduct(productName);
        sleep(1000);
        productPage.addToCartWithValidation();

        homePage = productPage.clickHome();
        sleep(1000);

        // Add same product second time
        productPage = homePage.selectProduct(productName);
        sleep(1000);
        productPage.addToCartWithValidation();

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        // Verify items in cart
        int itemCount = cartPage.getCartItemCount();
        assertThat(itemCount)
                .as("Cart should have multiple entries of same product")
                .isGreaterThan(0);

        System.out.println("✓ Same product added multiple times");
        System.out.println("  - Cart item count: " + itemCount);
    }

    @Test
    @Order(9)
    @DisplayName("Cart Persists Across Navigation")
    public void testCartPersistsAcrossNavigation() {
        System.out.println("TEST: Cart Persists Across Navigation");

        // Add product
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        String productName = productPage.getProductName();
        productPage.addToCartWithValidation();

        // Navigate to home
        homePage = productPage.clickHome();
        sleep(1000);

        // Navigate back to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        // Verify product still in cart
        assertThat(cartPage.isProductInCart(productName))
                .as("Product should persist in cart")
                .isTrue();

        System.out.println("✓ Cart persists across navigation");
    }

    @Test
    @Order(10)
    @DisplayName("Delete All Items from Cart")
    public void testDeleteAllItemsFromCart() {
        System.out.println("TEST: Delete All Items from Cart");

        // Add products
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        productPage.addToCartWithValidation();

        homePage = productPage.clickHome();
        sleep(1000);

        productPage = homePage.selectProduct("Nokia lumia 1520");
        sleep(1000);
        productPage.addToCartWithValidation();

        // Go to cart
        cartPage = homePage.clickCart();
        sleep(2000);

        int initialCount = cartPage.getCartItemCount();
        System.out.println("  - Initial items: " + initialCount);

        // Delete all items
        while (cartPage.getCartItemCount() > 0) {
            cartPage.deleteFirstItem();
            sleep(1000);
        }

        // Verify cart is empty
        assertThat(cartPage.isCartEmpty())
                .as("Cart should be empty")
                .isTrue();

        System.out.println("✓ All items deleted from cart");
    }
}
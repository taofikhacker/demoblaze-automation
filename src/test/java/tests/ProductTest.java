package tests;

import org.junit.jupiter.api.*;
import pages.ProductPage;
import static org.assertj.core.api.Assertions.*;

/**
 * Test class for Product functionality
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProductTest extends BaseTest {

    private ProductPage productPage;

    @Test
    @Order(1)
    @DisplayName("Verify Products are Displayed on Home Page")
    public void testProductsDisplayed() {
        System.out.println("TEST: Verify Products are Displayed");

        // Verify products are visible
        int productCount = homePage.getProductCount();

        assertThat(productCount)
                .as("Products should be displayed on home page")
                .isGreaterThan(0);

        System.out.println("✓ Found " + productCount + " products on home page");
    }

    @Test
    @Order(2)
    @DisplayName("Filter Products by Phones Category")
    public void testFilterByPhonesCategory() {
        System.out.println("TEST: Filter by Phones Category");

        // Click on Phones category
        homePage.selectPhonesCategory();

        // Verify products are displayed
        int productCount = homePage.getProductCount();

        assertThat(productCount)
                .as("Phone products should be displayed")
                .isGreaterThan(0);

        System.out.println("✓ Phones category shows " + productCount + " products");
    }

    @Test
    @Order(3)
    @DisplayName("Filter Products by Laptops Category")
    public void testFilterByLaptopsCategory() {
        System.out.println("TEST: Filter by Laptops Category");

        // Click on Laptops category
        homePage.selectLaptopsCategory();

        // Verify products are displayed
        int productCount = homePage.getProductCount();

        assertThat(productCount)
                .as("Laptop products should be displayed")
                .isGreaterThan(0);

        System.out.println("✓ Laptops category shows " + productCount + " products");
    }

    @Test
    @Order(4)
    @DisplayName("Filter Products by Monitors Category")
    public void testFilterByMonitorsCategory() {
        System.out.println("TEST: Filter by Monitors Category");

        // Click on Monitors category
        homePage.selectMonitorsCategory();

        // Verify products are displayed
        int productCount = homePage.getProductCount();

        assertThat(productCount)
                .as("Monitor products should be displayed")
                .isGreaterThan(0);

        System.out.println("✓ Monitors category shows " + productCount + " products");
    }

    @Test
    @Order(5)
    @DisplayName("View Product Details")
    public void testViewProductDetails() {
        System.out.println("TEST: View Product Details");

        // Select first product
        productPage = homePage.selectProductByIndex(0);

        sleep(1000);

        // Verify product details are visible
        assertThat(productPage.isProductNameVisible())
                .as("Product name should be visible")
                .isTrue();

        assertThat(productPage.isProductPriceVisible())
                .as("Product price should be visible")
                .isTrue();

        assertThat(productPage.isProductDescriptionVisible())
                .as("Product description should be visible")
                .isTrue();

        assertThat(productPage.isAddToCartButtonVisible())
                .as("Add to cart button should be visible")
                .isTrue();

        String productName = productPage.getProductName();
        String productPrice = productPage.getProductPrice();

        System.out.println("✓ Product details loaded successfully");
        System.out.println("  - Name: " + productName);
        System.out.println("  - Price: $" + productPrice);
    }

    @Test
    @Order(6)
    @DisplayName("View Specific Product - Samsung Galaxy S6")
    public void testViewSpecificProduct() {
        System.out.println("TEST: View Specific Product");

        // Select specific product
        productPage = homePage.selectProduct("Samsung galaxy s6");

        sleep(1000);

        // Verify product name
        String productName = productPage.getProductName();
        assertThat(productName)
                .as("Product name should be Samsung galaxy s6")
                .containsIgnoringCase("Samsung galaxy s6");

        // Verify price is displayed
        String price = productPage.getProductPrice();
        assertThat(price)
                .as("Price should not be empty")
                .isNotEmpty();

        System.out.println("✓ Samsung Galaxy S6 details loaded");
        System.out.println("  - Price: $" + price);
    }

    @Test
    @Order(7)
    @DisplayName("Add Product to Cart")
    public void testAddProductToCart() {
        System.out.println("TEST: Add Product to Cart");

        // Select a product
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);

        // Add to cart
        String alertText = productPage.clickAddToCart();

        // Verify success message
        assertThat(alertText)
                .as("Success message should be displayed")
                .containsIgnoringCase("Product added");

        System.out.println("✓ Product added to cart successfully");
        System.out.println("  - Alert: " + alertText);
    }

    @Test
    @Order(8)
    @DisplayName("Add Multiple Products to Cart")
    public void testAddMultipleProductsToCart() {
        System.out.println("TEST: Add Multiple Products to Cart");

        // Add first product
        productPage = homePage.selectProduct("Samsung galaxy s6");
        sleep(1000);
        boolean added1 = productPage.addToCartWithValidation();
        assertThat(added1).as("First product should be added").isTrue();

        // Go back to home
        productPage.clickHome();
        sleep(1000);

        // Add second product
        productPage = homePage.selectProduct("Nokia lumia 1520");
        sleep(1000);
        boolean added2 = productPage.addToCartWithValidation();
        assertThat(added2).as("Second product should be added").isTrue();

        System.out.println("✓ Multiple products added to cart");
    }

    @Test
    @Order(9)
    @DisplayName("Navigate Back to Home from Product Page")
    public void testNavigateBackToHome() {
        System.out.println("TEST: Navigate Back to Home");

        // Go to product page
        productPage = homePage.selectProductByIndex(0);
        sleep(1000);

        // Click home
        homePage = productPage.clickHome();
        sleep(1000);

        // Verify on home page
        int productCount = homePage.getProductCount();
        assertThat(productCount)
                .as("Should be back on home page with products")
                .isGreaterThan(0);

        System.out.println("✓ Successfully navigated back to home page");
    }

    @Test
    @Order(10)
    @DisplayName("Product Image is Displayed")
    public void testProductImageDisplayed() {
        System.out.println("TEST: Product Image is Displayed");

        // Select a product
        productPage = homePage.selectProductByIndex(0);
        sleep(1000);

        // Verify image is visible
        assertThat(productPage.isProductImageVisible())
                .as("Product image should be displayed")
                .isTrue();

        System.out.println("✓ Product image is displayed");
    }

    @Test
    @Order(11)
    @DisplayName("Browse Different Categories")
    public void testBrowseDifferentCategories() {
        System.out.println("TEST: Browse Different Categories");

        // Test Phones
        homePage.selectPhonesCategory();
        int phoneCount = homePage.getProductCount();
        System.out.println("  - Phones: " + phoneCount + " products");

        // Test Laptops
        homePage.selectLaptopsCategory();
        int laptopCount = homePage.getProductCount();
        System.out.println("  - Laptops: " + laptopCount + " products");

        // Test Monitors
        homePage.selectMonitorsCategory();
        int monitorCount = homePage.getProductCount();
        System.out.println("  - Monitors: " + monitorCount + " products");

        // Verify all categories have products
        assertThat(phoneCount).as("Phones should have products").isGreaterThan(0);
        assertThat(laptopCount).as("Laptops should have products").isGreaterThan(0);
        assertThat(monitorCount).as("Monitors should have products").isGreaterThan(0);

        System.out.println("✓ All categories browsed successfully");
    }
}
package utils;

/**
 * Test Data Helper Class
 * Contains test data for automation testing
 */
public class TestData {

    // Base URL
    public static final String BASE_URL = "https://www.demoblaze.com/";

    // =========================
    // 🔥 RUNTIME TEST USER
    // Dipakai untuk flow:
    // SignUpTest -> LoginTest
    // =========================
    public static String RUNTIME_USERNAME;
    public static String RUNTIME_PASSWORD;

    // =========================
    // Valid Test Users (OPTIONAL)
    // ⚠️ Jangan dipakai kalau belum signup manual
    // =========================
    public static class ValidUsers {
        public static final String USERNAME = "Testuas123";
        public static final String PASSWORD = "Testuas1234";

        public static final String USERNAME2 = "testuser456";
        public static final String PASSWORD2 = "testpass456";
    }

    // =========================
    // Invalid Test Data
    // =========================
    public static class InvalidData {
        public static final String INVALID_USERNAME = "nonexistentuser999";
        public static final String INVALID_PASSWORD = "wrongpassword999";
        public static final String EMPTY_STRING = "";
        public static final String SHORT_USERNAME = "ab";
        public static final String SPECIAL_CHARS = "user@#$%";
    }

    // =========================
    // Product Names
    // =========================
    public static class Products {
        // Phones
        public static final String SAMSUNG_S6 = "Samsung galaxy s6";
        public static final String NOKIA_LUMIA = "Nokia lumia 1520";
        public static final String NEXUS_6 = "Nexus 6";
        public static final String SAMSUNG_S7 = "Samsung galaxy s7";
        public static final String IPHONE_6 = "Iphone 6 32gb";
        public static final String SONY_XPERIA = "Sony xperia z5";
        public static final String HTC_ONE = "HTC One M9";

        // Laptops
        public static final String SONY_VAIO_I5 = "Sony vaio i5";
        public static final String SONY_VAIO_I7 = "Sony vaio i7";
        public static final String MACBOOK_AIR = "MacBook air";
        public static final String DELL_I7 = "Dell i7 8gb";
        public static final String DELL_2017 = "2017 Dell 15.6 Inch";
        public static final String MACBOOK_PRO = "MacBook Pro";

        // Monitors
        public static final String APPLE_MONITOR = "Apple monitor 24";
        public static final String ASUS_MONITOR = "ASUS Full HD";
    }

    // =========================
    // Checkout Data
    // =========================
    public static class CheckoutData {
        public static final String NAME = "John Doe";
        public static final String COUNTRY = "United States";
        public static final String CITY = "New York";
        public static final String CREDIT_CARD = "1234567890123456";
        public static final String MONTH = "12";
        public static final String YEAR = "2025";

        public static final String NAME2 = "Jane Smith";
        public static final String COUNTRY2 = "Indonesia";
        public static final String CITY2 = "Jakarta";
        public static final String CREDIT_CARD2 = "9876543210987654";
    }

    // =========================
    // Alert Messages
    // =========================
    public static class AlertMessages {
        public static final String SIGNUP_SUCCESS = "Sign up successful";
        public static final String USER_EXISTS = "This user already exist";
        public static final String PRODUCT_ADDED = "Product added";
        public static final String USER_NOT_EXIST = "User does not exist";
        public static final String WRONG_PASSWORD = "Wrong password";
        public static final String ORDER_SUCCESS = "Thank you for your purchase";
    }

    // =========================
    // Helper Methods
    // =========================
    public static String generateUniqueUsername(String prefix) {
        return prefix + "_" + System.currentTimeMillis();
    }

    public static String generateRandomEmail() {
        return "user" + System.currentTimeMillis() + "@test.com";
    }

    public static String generateRandomPhone() {
        return "08" + (long) (Math.random() * 10000000000L);
    }
}

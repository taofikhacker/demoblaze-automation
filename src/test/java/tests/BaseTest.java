package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.apache.commons.io.FileUtils;
import pages.HomePage;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

/**
 * Base Test class with common setup and teardown methods
 */
public class BaseTest {

    protected WebDriver driver;
    protected HomePage homePage;

    protected static final String BASE_URL = "https://www.demoblaze.com/";
    protected static final String BROWSER = System.getProperty("browser", "chrome");
    protected static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "false"));

    protected static final String SCREENSHOT_DIR = "test-screenshots/";

    @BeforeEach
    public void setUp(TestInfo testInfo) {
        driver = initializeDriver(BROWSER);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().window().maximize();

        driver.get(BASE_URL);
        homePage = new HomePage(driver);

        System.out.println("✓ Test started: " + testInfo.getDisplayName());
    }

    @AfterEach
    public void tearDown(TestInfo testInfo) {
        if (driver != null) {
            takeScreenshot(testInfo.getDisplayName());
            driver.quit();
            System.out.println("✓ Test completed: " + testInfo.getDisplayName());
        }
    }

    /**
     * Initialize WebDriver based on browser type
     */
    private WebDriver initializeDriver(String browser) {
        switch (browser.toLowerCase()) {

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                return new FirefoxDriver();

            case "edge":
                WebDriverManager.edgedriver().setup();
                return new EdgeDriver();

            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();

                ChromeOptions options = new ChromeOptions();
                options.setPageLoadStrategy(PageLoadStrategy.EAGER);
                options.addArguments("--disable-notifications");
                options.addArguments("--disable-popup-blocking");
                options.addArguments("--disable-gpu");
                options.addArguments("--no-sandbox");
                options.addArguments("--remote-allow-origins=*");

                if (HEADLESS) {
                    options.addArguments("--headless=new");
                }

                return new ChromeDriver(options);
        }
    }

    /**
     * Take screenshot
     */
    protected void takeScreenshot(String testName) {
        try {
            File directory = new File(SCREENSHOT_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
            File destFile = new File(SCREENSHOT_DIR + fileName);

            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, destFile);

            System.out.println("📸 Screenshot saved: " + destFile.getPath());

        } catch (Exception e) {
            System.err.println("❌ Screenshot failed: " + e.getMessage());
        }
    }

    protected void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    protected void navigateToHome() {
        driver.get(BASE_URL);
    }
}

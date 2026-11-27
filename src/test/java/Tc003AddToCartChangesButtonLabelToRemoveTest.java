// Test case: Es9H9TXAH2-7JRgLRT75f - Add to cart changes button label to Remove

package src.test.java;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Tc003AddToCartChangesButtonLabelToRemoveTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void setUp() throws IOException {
        Properties properties = new Properties();
        try (InputStream input = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(input);
        }

        ChromeOptions options = new ChromeOptions();
        options.setAcceptInsecureCerts(Boolean.parseBoolean(properties.getProperty("app.ignore.https.errors", "false")));
        options.addArguments("--disable-features=PasswordLeakDetection,PasswordLeakToggleMove,SafeBrowsingEnhancedProtection");
        options.setExperimentalOption("prefs", java.util.Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        inventoryPage = new InventoryPage(driver);
        inventoryPage.open(properties.getProperty("app.url"));
        inventoryPage.login(properties.getProperty("app.username"), System.getenv("APP_PASSWORD"));
        inventoryPage.waitForProductsPage(wait);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void tc003AddToCartChangesButtonLabelToRemove() {
        // step 1
        inventoryPage.addBackpackToCart(wait);
        Assert.assertEquals(inventoryPage.getBackpackButtonText(wait), "Remove", "Step 1: button label should change to Remove");
    }

    private static class InventoryPage {
        private final WebDriver driver;

        private static final By PRODUCTS_TITLE = By.cssSelector("[data-test=\"title\"]");
        private static final By ADD_TO_CART_BACKPACK = By.cssSelector("[data-test=\"add-to-cart-sauce-labs-backpack\"]");
        private static final By REMOVE_BACKPACK = By.cssSelector("[data-test=\"remove-sauce-labs-backpack\"]");

        private InventoryPage(WebDriver driver) {
            this.driver = driver;
        }

        private void open(String baseUrl) {
            driver.get(baseUrl);
        }

        private void login(String username, String password) {
            driver.findElement(By.id("user-name")).sendKeys(username);
            driver.findElement(By.id("password")).sendKeys(password);
            driver.findElement(By.id("login-button")).click();
        }

        private void waitForProductsPage(WebDriverWait wait) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(PRODUCTS_TITLE));
        }

        private void addBackpackToCart(WebDriverWait wait) {
            wait.until(ExpectedConditions.elementToBeClickable(ADD_TO_CART_BACKPACK)).click();
        }

        private String getBackpackButtonText(WebDriverWait wait) {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(REMOVE_BACKPACK)).getText();
        }
    }
}
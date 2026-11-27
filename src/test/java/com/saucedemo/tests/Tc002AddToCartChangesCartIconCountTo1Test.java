// Test case: D-uiFktB6ppZEk5FGl0Ln - Add to cart changes cart icon count to 1

package com.saucedemo.tests;

import com.saucedemo.pages.InventoryPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Tc002AddToCartChangesCartIconCountTo1Test {
    private WebDriver driver;
    private WebDriverWait wait;
    private Properties properties;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void setUp() throws IOException {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            properties.load(fis);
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
        driver.get(properties.getProperty("app.url"));
        inventoryPage = new InventoryPage(driver, wait);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void tc002AddToCartChangesCartIconCountTo1() {
        // step 1
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1", "Step 1: cart icon count should be 1");
    }
}
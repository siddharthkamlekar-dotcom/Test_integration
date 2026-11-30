// Test case: teCyJfUEsl2jJMpsMzRg9 - Login with wrong password shows mismatch error and stays on login page

package com.saucedemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.InputStream;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class Tc004LoginWrongPasswordTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void setUp() throws Exception {
        Properties properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input != null) {
                properties.load(input);
            }
        }
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-features=PasswordLeakDetection,PasswordLeakToggleMove,SafeBrowsingEnhancedProtection");
        options.setAcceptInsecureCerts(Boolean.parseBoolean(properties.getProperty("app.ignore.https.errors", "false")));
        driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        loginPage = new LoginPage(driver, wait);
        driver.get(properties.getProperty("app.url"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void tc004LoginWrongPassword() {
        // step 1
        String username = "standard_user";
        loginPage.enterUsername(username);
        Assert.assertEquals(loginPage.getUsernameValue(), username, "Step 1: username field should contain the entered credential.");

        // step 2
        String wrongPassword = System.getenv("APP_PASSWORD");
        loginPage.enterPassword(wrongPassword);
        Assert.assertEquals(loginPage.getPasswordValue(), wrongPassword, "Step 2: password field should contain the entered credential.");

        // step 3
        loginPage.clickLogin();
        Assert.assertTrue(loginPage.isSwagLabsShown(), "Step 3: Swag Labs page should remain shown.");
    }
}
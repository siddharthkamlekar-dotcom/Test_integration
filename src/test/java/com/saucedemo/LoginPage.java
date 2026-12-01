package com.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class LoginPage {
    private static final By USERNAME = By.cssSelector("[data-test=\"username\"]");
    private static final By PASSWORD = By.cssSelector("[data-test=\"password\"]");
    private static final By LOGIN_BUTTON = By.cssSelector("[data-test=\"login-button\"]");
    private static final By SWAG_LABS = By.id("root");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME)).clear();
        driver.findElement(USERNAME).sendKeys(username);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD)).clear();
        driver.findElement(PASSWORD).sendKeys(password);
    }

    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_BUTTON)).click();
    }

    public String getUsernameValue() {
        return driver.findElement(USERNAME).getAttribute("value");
    }

    public String getPasswordValue() {
        return driver.findElement(PASSWORD).getAttribute("value");
    }

    public boolean isSwagLabsShown() {
        WebElement root = wait.until(ExpectedConditions.visibilityOfElementLocated(SWAG_LABS));
        return root.isDisplayed();
    }
        public void qaCheck() {
    }
}

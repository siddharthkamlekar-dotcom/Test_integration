package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final By ADD_TO_CART_BACKPACK = By.cssSelector("[data-test=\"add-to-cart-sauce-labs-backpack\"]");
    private static final By CART_LINK = By.cssSelector("[data-test=\"shopping-cart-link\"]");

    public InventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(ADD_TO_CART_BACKPACK)).click();
    }

    public boolean isCartLinkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(CART_LINK)).isDisplayed();
    }
}
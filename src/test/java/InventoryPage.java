import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage {
    private final WebDriver driver;

    private static final By PRODUCTS_TITLE = By.cssSelector("[data-test=\"title\"]");
    private static final By ADD_TO_CART_BACKPACK = By.cssSelector("[data-test=\"add-to-cart-sauce-labs-backpack\"]");
    private static final By REMOVE_BACKPACK = By.cssSelector("[data-test=\"remove-sauce-labs-backpack\"]");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
    }

    public void login(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    public void waitForProductsPage(WebDriverWait wait) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(PRODUCTS_TITLE));
    }

    public void addBackpackToCart(WebDriverWait wait) {
        wait.until(ExpectedConditions.elementToBeClickable(ADD_TO_CART_BACKPACK)).click();
    }

    public String getBackpackButtonText(WebDriverWait wait) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(REMOVE_BACKPACK)).getText();
    }
}
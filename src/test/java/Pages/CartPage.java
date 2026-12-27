package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

// Page Object class for the Shopping Cart page (/cart.html)
public class CartPage {
    public WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Elements
    public WebElement getPageTitle() {
        return driver.findElement(By.className("title"));
    }

    public List<WebElement> getCartItems() {
        return driver.findElements(By.className("cart_item"));
    }

    public List<WebElement> getCartItemNames() {
        return driver.findElements(By.className("inventory_item_name"));
    }

    public List<WebElement> getCartItemPrices() {
        return driver.findElements(By.className("inventory_item_price"));
    }

    public List<WebElement> getCartItemDescriptions() {
        return driver.findElements(By.className("inventory_item_desc"));
    }

    public List<WebElement> getCartItemQuantities() {
        return driver.findElements(By.className("cart_quantity"));
    }

    public WebElement getContinueShoppingButton() {
        return driver.findElement(By.id("continue-shopping"));
    }

    public WebElement getCheckoutButton() {
        return driver.findElement(By.id("checkout"));
    }

    // Builds dynamic remove button ID from product name (e.g. "Sauce Labs Backpack" -> "remove-sauce-labs-backpack")
    public void removeProductByName(String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-");
        driver.findElement(By.id("remove-" + formattedName)).click();
    }

    public void clickCheckout() {
        getCheckoutButton().click();
    }

    public void clickContinueShopping() {
        getContinueShoppingButton().click();
    }


}

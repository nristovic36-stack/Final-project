package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Page Object class for the Product Details page (/inventory-item.html)
public class ProductDetailsPage {
    public WebDriver driver;

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Elements
    public WebElement getProductName() {
        return driver.findElement(By.className("inventory_details_name"));
    }

    public WebElement getProductDescription() {
        return driver.findElement(By.className("inventory_details_desc"));
    }

    public WebElement getProductPrice() {
        return driver.findElement(By.className("inventory_details_price"));
    }

    public WebElement getProductImage() {
        return driver.findElement(By.className("inventory_details_img"));
    }

    public WebElement getAddToCartButton() {
        return driver.findElement(By.id("add-to-cart"));
    }

    public WebElement getRemoveButton() {
        return driver.findElement(By.id("remove"));
    }

    public WebElement getBackToProductsButton() {
        return driver.findElement(By.id("back-to-products"));
    }

    // Actions
    public void clickAddToCart() {
        getAddToCartButton().click();
    }

    public void clickRemove() {
        getRemoveButton().click();
    }

    public void clickBackToProducts() {
        getBackToProductsButton().click();
    }

}

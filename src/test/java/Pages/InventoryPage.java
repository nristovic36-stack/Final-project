package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

// Page Object class for the Products / Inventory page (/inventory.html)
public class InventoryPage {
    public WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getPageTitle() {
        return driver.findElement(By.className("title"));
    }

    // Sort dropdown and options
    public WebElement getSortDropdown() {
        return driver.findElement(By.className("product_sort_container"));
    }

    public WebElement getSortOptionAZ() {
        return driver.findElement(By.cssSelector(".product_sort_container option[value='az']"));
    }

    public WebElement getSortOptionZA() {
        return driver.findElement(By.cssSelector(".product_sort_container option[value='za']"));
    }

    public WebElement getSortOptionPriceLowToHigh() {
        return driver.findElement(By.cssSelector(".product_sort_container option[value='lohi']"));
    }

    public WebElement getSortOptionPriceHighToLow() {
        return driver.findElement(By.cssSelector(".product_sort_container option[value='hilo']"));
    }

    // Header cart elements
    public WebElement getCartContainer() {
        return driver.findElement(By.id("shopping_cart_container"));
    }

    public WebElement getCartIcon() {
        return driver.findElement(By.className("shopping_cart_link"));
    }

    public WebElement getCartBadge() {
        return driver.findElement(By.className("shopping_cart_badge"));
    }

    public List<WebElement> getCartBadges() {
        return driver.findElements(By.className("shopping_cart_badge"));
    }

    // Product lists and generic buttons
    public List<WebElement> getProductNames() {
        return driver.findElements(By.className("inventory_item_name"));
    }

    public List<WebElement> getProductPrices() {
        return driver.findElements(By.className("inventory_item_price"));
    }

    public List<WebElement> getProductDescriptions() {
        return driver.findElements(By.className("inventory_item_desc"));
    }

    public List<WebElement> getProductImages() {
        return driver.findElements(By.cssSelector(".inventory_item_img img"));
    }

    public List<WebElement> getAllAddToCartButtons() {
        return driver.findElements(By.cssSelector("button[id^='add-to-cart']"));
    }

    public List<WebElement> getAllRemoveButtons() {
        return driver.findElements(By.cssSelector("button[id^='remove']"));
    }

    // Individual product titles
    public WebElement getBackpackTitle() {
        return driver.findElement(By.id("item_4_title_link"));
    }

    public WebElement getBikeLightTitle() {
        return driver.findElement(By.id("item_0_title_link"));
    }

    public WebElement getBoltTShirtTitle() {
        return driver.findElement(By.id("item_1_title_link"));
    }

    public WebElement getFleeceJacketTitle() {
        return driver.findElement(By.id("item_5_title_link"));
    }

    public WebElement getOnesieTitle() {
        return driver.findElement(By.id("item_2_title_link"));
    }

    public WebElement getRedTShirtTitle() {
        return driver.findElement(By.id("item_3_title_link"));
    }

    // Individual product images
    public WebElement getBackpackImage() {
        return driver.findElement(By.id("item_4_img_link"));
    }

    public WebElement getBikeLightImage() {
        return driver.findElement(By.id("item_0_img_link"));
    }

    public WebElement getBoltTShirtImage() {
        return driver.findElement(By.id("item_1_img_link"));
    }

    public WebElement getFleeceJacketImage() {
        return driver.findElement(By.id("item_5_img_link"));
    }

    public WebElement getOnesieImage() {
        return driver.findElement(By.id("item_2_img_link"));
    }

    public WebElement getRedTShirtImage() {
        return driver.findElement(By.id("item_3_img_link"));
    }

    // Individual Add to Cart buttons
    public WebElement getAddBackpackButton() {
        return driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
    }

    public WebElement getAddBikeLightButton() {
        return driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"));
    }

    public WebElement getAddBoltTShirtButton() {
        return driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
    }

    public WebElement getAddFleeceJacketButton() {
        return driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));
    }

    public WebElement getAddOnesieButton() {
        return driver.findElement(By.id("add-to-cart-sauce-labs-onesie"));
    }

    public WebElement getAddRedTShirtButton() {
        return driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)"));
    }

    // Individual Remove buttons
    public WebElement getRemoveBackpackButton() {
        return driver.findElement(By.id("remove-sauce-labs-backpack"));
    }

    public WebElement getRemoveBikeLightButton() {
        return driver.findElement(By.id("remove-sauce-labs-bike-light"));
    }

    public WebElement getRemoveBoltTShirtButton() {
        return driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt"));
    }

    public WebElement getRemoveFleeceJacketButton() {
        return driver.findElement(By.id("remove-sauce-labs-fleece-jacket"));
    }

    public WebElement getRemoveOnesieButton() {
        return driver.findElement(By.id("remove-sauce-labs-onesie"));
    }

    public WebElement getRemoveRedTShirtButton() {
        return driver.findElement(By.id("remove-test.allthethings()-t-shirt-(red)"));
    }

    // Footer elements
    public WebElement getTwitterLink() {
        return driver.findElement(By.cssSelector("a[data-test='social-twitter']"));
    }

    public WebElement getFacebookLink() {
        return driver.findElement(By.cssSelector("a[data-test='social-facebook']"));
    }

    public WebElement getLinkedInLink() {
        return driver.findElement(By.cssSelector("a[data-test='social-linkedin']"));
    }

    public WebElement getFooterCopyText() {
        return driver.findElement(By.className("footer_copy"));
    }

    // Actions and helper methods
    public void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void sortByNameAZ() {
        getSortDropdown().click();
        getSortOptionAZ().click();
    }

    public void sortByNameZA() {
        getSortDropdown().click();
        getSortOptionZA().click();
    }

    public void sortByPriceLowToHigh() {
        getSortDropdown().click();
        getSortOptionPriceLowToHigh().click();
    }

    public void sortByPriceHighToLow() {
        getSortDropdown().click();
        getSortOptionPriceHighToLow().click();
    }

    public void clickBackpack() {
        getBackpackTitle().click();
    }

    public void clickBikeLight() {
        getBikeLightTitle().click();
    }

    public void clickBoltTShirt() {
        getBoltTShirtTitle().click();
    }

    public void clickFleeceJacket() {
        getFleeceJacketTitle().click();
    }

    public void clickOnesie() {
        getOnesieTitle().click();
    }

    public void clickRedTShirt() {
        getRedTShirtTitle().click();
    }

    public void addBackpackToCart() {
        getAddBackpackButton().click();
    }

    public void addBikeLightToCart() {
        getAddBikeLightButton().click();
    }

    public void addBoltTShirtToCart() {
        getAddBoltTShirtButton().click();
    }

    public void addFleeceJacketToCart() {
        getAddFleeceJacketButton().click();
    }

    public void addOnesieToCart() {
        getAddOnesieButton().click();
    }

    public void addRedTShirtToCart() {
        getAddRedTShirtButton().click();
    }

    public void removeBackpackFromCart() {
        getRemoveBackpackButton().click();
    }

    public void removeBikeLightFromCart() {
        getRemoveBikeLightButton().click();
    }

    public void removeBoltTShirtFromCart() {
        getRemoveBoltTShirtButton().click();
    }

    public void removeFleeceJacketFromCart() {
        getRemoveFleeceJacketButton().click();
    }

    public void removeOnesieFromCart() {
        getRemoveOnesieButton().click();
    }

    public void removeRedTShirtFromCart() {
        getRemoveRedTShirtButton().click();
    }

    public void clickCartIcon() {
        getCartIcon().click();
    }

    // Always clicks index 0 because each clicked button changes from "Add to cart" to "Remove"
    public void addMultipleProducts(int count) {
        for (int i = 0; i < count; i++) {
            getAllAddToCartButtons().get(0).click();
        }
    }

    // Removes all added products from the Inventory page
    public void removeAllProducts() {
        for (int i = 0; i < 6; i++) {
            if (!getAllRemoveButtons().isEmpty()) {
                getAllRemoveButtons().get(0).click();
            }
        }
    }
}

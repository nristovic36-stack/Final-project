package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests for Inventory sorting and adding/removing products on the Products page
public class InventoryTest extends BaseTest {

    // Log in as standard_user and reset cart before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    // TC_11: Sort products alphabetically from Z to A
    @Test(priority = 1)
    public void sortProductsNameZToA() {
        inventoryPage.sortByNameZA();
        Assert.assertEquals(inventoryPage.getProductNames().get(0).getText(), "Test.allTheThings() T-Shirt (Red)");
    }

    // TC_12: Sort products alphabetically from A to Z
    @Test(priority = 2)
    public void sortProductsNameAToZ() {
        inventoryPage.sortByNameZA();
        inventoryPage.sortByNameAZ();
        Assert.assertEquals(inventoryPage.getProductNames().get(0).getText(), "Sauce Labs Backpack");
    }

    // TC_13: Sort products by price ascending (low to high)
    @Test(priority = 3)
    public void sortProductsPriceLowToHigh() {
        inventoryPage.sortByPriceLowToHigh();
        Assert.assertEquals(inventoryPage.getProductPrices().get(0).getText(), "$7.99");
    }

    // TC_14: Sort products by price descending (high to low)
    @Test(priority = 4)
    public void sortProductsPriceHighToLow() {
        inventoryPage.sortByPriceHighToLow();
        Assert.assertEquals(inventoryPage.getProductPrices().get(0).getText(), "$49.99");
    }

    // TC_15: Add 1 product to cart and verify badge updates to 1
    @Test(priority = 5)
    public void addOneProductToCart() {
        inventoryPage.addMultipleProducts(1);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }

    // TC_16: Add all 6 products to cart and verify badge updates to 6
    @Test(priority = 6)
    public void addAllSixProductsToCart() {
        inventoryPage.addMultipleProducts(6);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "6");
    }

    // TC_17: Remove 1 item when 2 items are in cart
    @Test(priority = 7)
    public void removeOneProductFromCart() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "2");

        inventoryPage.removeBackpackFromCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
        Assert.assertTrue(inventoryPage.getAddBackpackButton().isDisplayed());
    }

    // TC_18: Remove all 6 products from cart on Inventory page
    @Test(priority = 8)
    public void removeAllSixProductsFromCart() {
        inventoryPage.addMultipleProducts(6);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "6");

        inventoryPage.removeAllProducts();
        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
        Assert.assertEquals(inventoryPage.getAllAddToCartButtons().size(), 6);
    }

    // TC_75: Remove single item from cart and verify badge disappears for standard_user
    @Test(priority = 9)
    public void removeProductStandardUser() {
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        inventoryPage.removeBackpackFromCart();

        Assert.assertTrue(inventoryPage.getCartBadges().isEmpty());
        Assert.assertTrue(inventoryPage.getAddBackpackButton().isDisplayed());
    }

    // BUG-07: Known issue - 'Remove' button on Inventory page does not remove items for problem_user
    @Test(priority = 10)
    public void removeProductProblemUser() {
        sidebarPage.logout();
        loginPage.login("problem_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        inventoryPage.removeBackpackFromCart();

        Assert.assertFalse(inventoryPage.getCartBadges().isEmpty());
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }

}

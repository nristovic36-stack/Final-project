package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {


    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }


    @Test(priority = 1)
    public void sortProductsNameZToA() {
        inventoryPage.sortByNameZA();
        Assert.assertEquals(inventoryPage.getProductNames().get(0).getText(), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test(priority = 2)
    public void sortProductsNameAToZ() {
        inventoryPage.sortByNameZA();
        inventoryPage.sortByNameAZ();
        Assert.assertEquals(inventoryPage.getProductNames().get(0).getText(), "Sauce Labs Backpack");
    }

    @Test(priority = 3)
    public void sortProductsPriceLowToHigh() {
        inventoryPage.sortByPriceLowToHigh();
        Assert.assertEquals(inventoryPage.getProductPrices().get(0).getText(), "$7.99");
    }

    @Test(priority = 4)
    public void sortProductsPriceHighToLow() {
        inventoryPage.sortByPriceHighToLow();
        Assert.assertEquals(inventoryPage.getProductPrices().get(0).getText(), "$49.99");
    }

    @Test(priority = 5)
    public void addOneProductToCart() {
        inventoryPage.addMultipleProducts(1);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }

    @Test(priority = 6)
    public void addAllSixProductsToCart() {
        inventoryPage.addMultipleProducts(6);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "6");
    }

    @Test(priority = 7)
    public void removeOneProductFromCart() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "2");

        inventoryPage.removeBackpackFromCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
        Assert.assertTrue(inventoryPage.getAddBackpackButton().isDisplayed());
    }

    @Test(priority = 8)
    public void removeAllSixProductsFromCart() {
        inventoryPage.addMultipleProducts(6);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "6");

        inventoryPage.removeAllProducts();
        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
        Assert.assertEquals(inventoryPage.getAllAddToCartButtons().size(), 6);
    }

    @Test(priority = 9)
    public void removeProductStandardUser() {
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        inventoryPage.removeBackpackFromCart();

        Assert.assertTrue(inventoryPage.getCartBadges().isEmpty());
        Assert.assertTrue(inventoryPage.getAddBackpackButton().isDisplayed());
    }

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

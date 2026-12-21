package Tests;

import Base.BaseTest;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        driver.manage().deleteAllCookies();
        ((JavascriptExecutor) driver).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        driver.navigate().refresh();
    }

    @Test(priority = 1)
    public void sortProductsNameZToA() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.sortByNameZA();
        Assert.assertEquals(inventoryPage.getProductNames().get(0).getText(), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test(priority = 2)
    public void sortProductsNameAToZ() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.sortByNameZA();
        inventoryPage.sortByNameAZ();
        Assert.assertEquals(inventoryPage.getProductNames().get(0).getText(), "Sauce Labs Backpack");
    }

    @Test(priority = 3)
    public void sortProductsPriceLowToHigh() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.sortByPriceLowToHigh();
        Assert.assertEquals(inventoryPage.getProductPrices().get(0).getText(), "$7.99");
    }

    @Test(priority = 4)
    public void sortProductsPriceHighToLow() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.sortByPriceHighToLow();
        Assert.assertEquals(inventoryPage.getProductPrices().get(0).getText(), "$49.99");
    }

    @Test(priority = 5)
    public void addOneProductToCart() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addMultipleProducts(1);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }

    @Test(priority = 6)
    public void addAllSixProductsToCart() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addMultipleProducts(6);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "6");
    }

    @Test(priority = 7)
    public void removeOneProductDecreasesCartBadge() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "2");

        inventoryPage.removeBackpackFromCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
        Assert.assertTrue(inventoryPage.getAddBackpackButton().isDisplayed());
    }

    @Test(priority = 8)
    public void removeAllSixProductsFromCart() {
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addMultipleProducts(6);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "6");

        inventoryPage.removeAllProducts();
        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
        Assert.assertEquals(inventoryPage.getAllAddToCartButtons().size(), 6);
    }

    @Test(priority = 9)
    public void userCanRemoveProductFromCartStandardUser() {
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        inventoryPage.removeBackpackFromCart();

        boolean badgeDisplayed = false;
        try {
            badgeDisplayed = inventoryPage.getCartBadge().isDisplayed();
        } catch (Exception e) {
        }

        Assert.assertFalse(badgeDisplayed);
        Assert.assertTrue(inventoryPage.getAddBackpackButton().isDisplayed());
    }

    @Test(priority = 10)
    public void userCanRemoveProductFromCartProblemUser() {
        loginPage.login("problem_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        inventoryPage.removeBackpackFromCart();

        boolean badgeDisplayed = false;
        try {
            badgeDisplayed = inventoryPage.getCartBadge().isDisplayed();
        } catch (Exception e) {
        }

        Assert.assertTrue(badgeDisplayed);
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }


}

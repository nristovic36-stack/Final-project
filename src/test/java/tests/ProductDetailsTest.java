package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    @Test(priority = 1)
    public void openBackpackDetails() {
        inventoryPage.clickBackpack();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=4"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Backpack");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$29.99");
    }

    @Test(priority = 2)
    public void openBikeLightDetails() {
        inventoryPage.clickBikeLight();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=0"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Bike Light");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$9.99");
    }

    @Test(priority = 3)
    public void openBoltTShirtDetails() {
        inventoryPage.clickBoltTShirt();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=1"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$15.99");
    }

    @Test(priority = 4)
    public void openFleeceJacketDetails() {
        inventoryPage.clickFleeceJacket();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=5"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Fleece Jacket");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$49.99");
    }

    @Test(priority = 5)
    public void openOnesieDetails() {
        inventoryPage.clickOnesie();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=2"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Onesie");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$7.99");
    }

    @Test(priority = 6)
    public void openRedTShirtDetails() {
        inventoryPage.clickRedTShirt();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=3"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Test.allTheThings() T-Shirt (Red)");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$15.99");
    }

    @Test(priority = 7)
    public void openProductDetailsByClickingImage() {
        inventoryPage.getBackpackImage().click();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=4"));
    }

    @Test(priority = 8)
    public void addAndRemoveProductOnDetailsPage() {
        inventoryPage.clickBackpack();
        productDetailsPage.clickAddToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        productDetailsPage.clickRemove();
        Assert.assertTrue(productDetailsPage.getAddToCartButton().isDisplayed());
    }

    @Test(priority = 9)
    public void backToProductsReturnsToInventory() {
        inventoryPage.clickBackpack();
        productDetailsPage.clickBackToProducts();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }


}
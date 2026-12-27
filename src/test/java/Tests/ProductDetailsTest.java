package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests for Product Details pages, item verification, and navigation
public class ProductDetailsTest extends BaseTest {

    // Log in as standard_user and clear cart before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    // TC_21: Open Sauce Labs Backpack details page (ID: 4) and verify title and price
    @Test(priority = 1)
    public void openBackpackDetails() {
        inventoryPage.clickBackpack();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=4"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Backpack");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$29.99");
    }

    // TC_22: Open Sauce Labs Bike Light details page (ID: 0) and verify title and price
    @Test(priority = 2)
    public void openBikeLightDetails() {
        inventoryPage.clickBikeLight();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=0"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Bike Light");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$9.99");
    }

    // TC_23: Open Sauce Labs Bolt T-Shirt details page (ID: 1) and verify title and price
    @Test(priority = 3)
    public void openBoltTShirtDetails() {
        inventoryPage.clickBoltTShirt();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=1"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Bolt T-Shirt");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$15.99");
    }

    // TC_24: Open Sauce Labs Fleece Jacket details page (ID: 5) and verify title and price
    @Test(priority = 4)
    public void openFleeceJacketDetails() {
        inventoryPage.clickFleeceJacket();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=5"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Fleece Jacket");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$49.99");
    }

    // TC_25: Open Sauce Labs Onesie details page (ID: 2) and verify title and price
    @Test(priority = 5)
    public void openOnesieDetails() {
        inventoryPage.clickOnesie();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=2"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Sauce Labs Onesie");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$7.99");
    }

    // TC_26: Open Test.allTheThings() T-Shirt (Red) details page (ID: 3) and verify title and price
    @Test(priority = 6)
    public void openRedTShirtDetails() {
        inventoryPage.clickRedTShirt();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=3"));
        Assert.assertEquals(productDetailsPage.getProductName().getText(), "Test.allTheThings() T-Shirt (Red)");
        Assert.assertEquals(productDetailsPage.getProductPrice().getText(), "$15.99");
    }

    // TC_27: Open product details page by clicking on product image
    @Test(priority = 7)
    public void openProductDetailsByClickingImage() {
        inventoryPage.getBackpackImage().click();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory-item.html?id=4"));
    }

    // TC_28: Add and remove product directly from the Product Details page
    @Test(priority = 8)
    public void addAndRemoveProductOnDetailsPage() {
        inventoryPage.clickBackpack();
        productDetailsPage.clickAddToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        productDetailsPage.clickRemove();
        Assert.assertTrue(productDetailsPage.getAddToCartButton().isDisplayed());
    }

    // TC_29: Verify 'Back to products' button redirects back to Inventory page
    @Test(priority = 9)
    public void backToProductsReturnsToInventory() {
        inventoryPage.clickBackpack();
        productDetailsPage.clickBackToProducts();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

}

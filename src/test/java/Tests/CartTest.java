package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    @Test(priority = 1)
    public void verifySingleItemInCart() {
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/cart.html"));
        Assert.assertEquals(cartPage.getCartItems().size(), 1);
        Assert.assertEquals(cartPage.getCartItemNames().get(0).getText(), "Sauce Labs Backpack");
    }

    @Test(priority = 2)
    public void verifyBackpackAndFleeceJacketInCart() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addFleeceJacketToCart();
        inventoryPage.clickCartIcon();

        Assert.assertEquals(cartPage.getCartItems().size(), 2);
        Assert.assertEquals(cartPage.getCartItemNames().get(0).getText(), "Sauce Labs Backpack");
        Assert.assertEquals(cartPage.getCartItemNames().get(1).getText(), "Sauce Labs Fleece Jacket");
    }

    @Test(priority = 3)
    public void verifyAllSixItemsInCart() {
        inventoryPage.addMultipleProducts(6);
        inventoryPage.clickCartIcon();

        Assert.assertEquals(cartPage.getCartItems().size(), 6);
    }

    @Test(priority = 4)
    public void removeItemFromCartPage() {
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.removeProductByName("Sauce Labs Backpack");

        Assert.assertEquals(cartPage.getCartItems().size(), 0);
    }

    @Test(priority = 5)
    public void cartRetainsItemsAfterPageRefresh() {
        inventoryPage.addBackpackToCart();
        driver.navigate().refresh();

        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }

    @Test(priority = 6)
    public void continueShoppingRedirectsToInventory() {
        inventoryPage.clickCartIcon();
        cartPage.clickContinueShopping();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }



    @Test(priority = 7)
    public void checkoutWithEmptyCartEdgeCase() {
        inventoryPage.clickCartIcon();
        Assert.assertEquals(cartPage.getCartItems().size(), 0);

        cartPage.clickCheckout();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/checkout-step-one.html"));

        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getTotalLabel().getText().contains("$0.00"));
        checkoutStepTwoPage.clickFinish();
        Assert.assertEquals(checkoutCompletePage.getCompleteHeader().getText(), "Thank you for your order!");
    }







}
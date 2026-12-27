package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests for Shopping Cart functionality and empty cart checkout edge case
public class CartTest extends BaseTest {

    // Log in and ensure cart is empty before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    // TC_30: Verify single added item appears in Cart
    @Test(priority = 1)
    public void verifySingleItemInCart() {
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/cart.html"));
        Assert.assertEquals(cartPage.getCartItems().size(), 1);
        Assert.assertEquals(cartPage.getCartItemNames().get(0).getText(), "Sauce Labs Backpack");
    }

    // TC_31: Verify multiple added items appear in Cart in expected order
    @Test(priority = 2)
    public void verifyBackpackAndFleeceJacketInCart() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addFleeceJacketToCart();
        inventoryPage.clickCartIcon();

        Assert.assertEquals(cartPage.getCartItems().size(), 2);
        Assert.assertEquals(cartPage.getCartItemNames().get(0).getText(), "Sauce Labs Backpack");
        Assert.assertEquals(cartPage.getCartItemNames().get(1).getText(), "Sauce Labs Fleece Jacket");
    }

    // TC_32: Verify all 6 products appear in Cart
    @Test(priority = 3)
    public void verifyAllSixItemsInCart() {
        inventoryPage.addMultipleProducts(6);
        inventoryPage.clickCartIcon();

        Assert.assertEquals(cartPage.getCartItems().size(), 6);
    }

    // TC_33: Remove item directly from Cart page
    @Test(priority = 4)
    public void removeItemFromCartPage() {
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.removeProductByName("Sauce Labs Backpack");

        Assert.assertEquals(cartPage.getCartItems().size(), 0);
    }

    // TC_34: Verify cart badge count persists after page reload
    @Test(priority = 5)
    public void cartAfterPageRefresh() {
        inventoryPage.addBackpackToCart();
        driver.navigate().refresh();

        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");
    }

    // TC_35: Verify 'Continue Shopping' redirects back to Inventory page
    @Test(priority = 6)
    public void continueShoppingRedirectsToInventory() {
        inventoryPage.clickCartIcon();
        cartPage.clickContinueShopping();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    // TC_36 / BUG-01: Known issue - checkout allows completing an order with an empty cart ($0.00 total)
    @Test(priority = 7)
    public void checkoutWithEmptyCart() {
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

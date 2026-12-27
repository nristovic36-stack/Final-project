package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests for Checkout Step One, Step Two, and Order Completion flows
public class CheckoutTest extends BaseTest {

    // Log in, add Backpack to cart, and navigate to Checkout Step One before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
    }

    // TC_48: Verify validation error when First Name is left empty
    @Test(priority = 1)
    public void checkoutWithEmptyFirstName() {
        checkoutStepOnePage.fillCustomerInfo("", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: First Name is required");
    }

    // TC_49: Verify validation error when Last Name is left empty
    @Test(priority = 2)
    public void checkoutWithEmptyLastName() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: Last Name is required");
    }

    // TC_50: Verify validation error when Postal Code is left empty
    @Test(priority = 3)
    public void checkoutWithEmptyPostalCode() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: Postal Code is required");
    }

    // TC_51: Verify 'Cancel' on Checkout Step One navigates back to Cart
    @Test(priority = 4)
    public void cancelOnStepOneReturnsToCart() {
        checkoutStepOnePage.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/cart.html"));
    }

    // TC_52: Verify 'Cancel' on Checkout Step Two navigates back to Inventory
    @Test(priority = 5)
    public void cancelOnStepTwoReturnsToInventory() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        checkoutStepTwoPage.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    // TC_53: Verify Payment and Shipping information labels on Checkout Step Two
    @Test(priority = 6)
    public void verifyPaymentAndShippingInfoOnCheckout() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepTwoPage.getPaymentInfoValue().getText(), "SauceCard #31337");
        Assert.assertEquals(checkoutStepTwoPage.getShippingInfoValue().getText(), "Free Pony Express Delivery!");
    }

    // TC_54: Complete E2E purchase flow and return to Inventory via 'Back Home'
    @Test(priority = 7)
    public void completePurchaseEndToEnd() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/checkout-step-two.html"));
        Assert.assertTrue(checkoutStepTwoPage.getTotalLabel().getText().contains("$32.39"));

        checkoutStepTwoPage.clickFinish();

        Assert.assertTrue(driver.getCurrentUrl().endsWith("/checkout-complete.html"));
        Assert.assertEquals(checkoutCompletePage.getCompleteHeader().getText(), "Thank you for your order!");

        checkoutCompletePage.clickBackHome();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }
}

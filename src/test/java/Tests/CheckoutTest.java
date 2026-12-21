package Tests;

import Base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
    }

    @Test(priority = 1)
    public void checkoutWithEmptyFirstName() {
        checkoutStepOnePage.fillCustomerInfo("", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: First Name is required");
    }

    @Test(priority = 2)
    public void checkoutWithEmptyLastName() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: Last Name is required");
    }

    @Test(priority = 3)
    public void checkoutWithEmptyPostalCode() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: Postal Code is required");
    }

    @Test(priority = 4)
    public void cancelOnStepOneReturnsToCart() {
        checkoutStepOnePage.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/cart.html"));
    }

    @Test(priority = 5)
    public void cancelOnStepTwoReturnsToInventory() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/checkout-step-two.html"));

        checkoutStepTwoPage.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test(priority = 6)
    public void verifyPaymentAndShippingInfoOnCheckout() {
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(checkoutStepTwoPage.getPaymentInfoValue().getText(), "SauceCard #31337");
        Assert.assertEquals(checkoutStepTwoPage.getShippingInfoValue().getText(), "Free Pony Express Delivery!");
    }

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

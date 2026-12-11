package tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartCombinationsTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.manage().deleteAllCookies();
        driver.navigate().to("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    @Test(priority = 1)
    public void addBackpackAndFleeceJacket() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addFleeceJacketToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$79.98"));
    }

    @Test(priority = 2)
    public void addBackpackAndBikeLight() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$39.98"));
    }

    @Test(priority = 3)
    public void addBackpackAndBoltTShirt() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addBoltTShirtToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$45.98"));
    }

    @Test(priority = 4)
    public void addBackpackAndOnesie() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addOnesieToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$37.98"));
    }

    @Test(priority = 5)
    public void addBackpackAndRedTShirt() {
        inventoryPage.addBackpackToCart();
        inventoryPage.addRedTShirtToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$45.98"));
    }

    @Test(priority = 6)
    public void addAllSixProductsAndVerifyTotalPrice() {
        inventoryPage.addMultipleProducts(6);
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$129.94"));
    }

    @Test(priority = 7)
    public void addBackpackAndFleeceJacketWithProblemUser() {
        sidebarPage.logout();
        loginPage.login("problem_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        inventoryPage.addFleeceJacketToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-one.html");
        Assert.assertEquals(checkoutStepOnePage.getErrorMessage().getText(), "Error: Last Name is required");
    }

    @Test(priority = 8)
    public void addBackpackAndBikeLightWithErrorUser() {
        sidebarPage.logout();
        loginPage.login("error_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        inventoryPage.addBikeLightToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        // Kod error_user-a sajt dozvoljava prelazak na korak 2 i bez prezimena
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/checkout-step-two.html");
        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$39.98"));
    }

    @Test(priority = 9)
    public void addBackpackAndOnesieWithPerformanceGlitchUser() {
        sidebarPage.logout();
        loginPage.login("performance_glitch_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        inventoryPage.addOnesieToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$37.98"));
    }

    @Test(priority = 10)
    public void addAllSixProductsWithVisualUser() {
        sidebarPage.logout();
        loginPage.login("visual_user", "secret_sauce");

        inventoryPage.addMultipleProducts(6);
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        checkoutStepOnePage.clickContinue();

        Assert.assertTrue(checkoutStepTwoPage.getItemTotalLabel().getText().contains("$129.94"));
    }

    @Test(priority = 11)
    public void loginWithLockedOutUserCannotAccessCart() {
        sidebarPage.logout();
        loginPage.login("locked_out_user", "secret_sauce");

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Sorry, this user has been locked out.");
    }
}

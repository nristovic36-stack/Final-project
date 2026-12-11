package tests;

import Base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
    }

    @Test(priority = 1)
    public void validLoginWithStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
        Assert.assertEquals(inventoryPage.getPageTitle().getText(), "Products");
    }

    @Test(priority = 2)
    public void lockedOutUserCannotLogin() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(priority = 3)
    public void lockedOutUserWithWrongPasswordShowsGenericError() {
        loginPage.login("locked_out_user", "wrong_password");
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 4)
    public void validLoginAfterLockedOutUserAttempt() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());

        driver.navigate().refresh();
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test(priority = 5)
    public void problemUserBrokenImagesVerification() {
        loginPage.login("problem_user", "secret_sauce");
        String firstImageSrc = inventoryPage.getProductImages().get(0).getAttribute("src");
        String secondImageSrc = inventoryPage.getProductImages().get(1).getAttribute("src");
        Assert.assertEquals(firstImageSrc, secondImageSrc);
    }

    @Test(priority = 6)
    public void performanceGlitchUserLoadTimeVerification() {
        loginPage.login("performance_glitch_user", "secret_sauce");
        WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driverWait.until(ExpectedConditions.urlContains("/inventory.html"));
        Assert.assertEquals(inventoryPage.getPageTitle().getText(), "Products");
    }

    @Test(priority = 7)
    public void errorUserLastNameFieldBugVerification() {
        loginPage.login("error_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        Assert.assertEquals(checkoutStepOnePage.getLastNameField().getAttribute("value"), "");
    }

    @Test(priority = 8)
    public void visualUserCartIconAlignmentBugVerification() {
        loginPage.login("visual_user", "secret_sauce");
        String cartContainerClass = inventoryPage.getCartContainer().getAttribute("class");
        Assert.assertTrue(cartContainerClass.contains("visual_failure"));
    }

    @Test(priority = 9)
    public void loginWithEmptyUsernameAndPassword() {
        loginPage.login("", "");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Username is required");
    }

    @Test(priority = 10)
    public void loginWithUsernameAndEmptyPassword() {
        loginPage.login("standard_user", "");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Password is required");
    }
}

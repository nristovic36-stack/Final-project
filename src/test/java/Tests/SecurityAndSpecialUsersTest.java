package Tests;

import Base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class SecurityAndSpecialUsersTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
    }

    @Test(priority = 1)
    public void accessCartWithoutLoginShowsError() {
        String baseUrl = driver.getCurrentUrl();
        driver.navigate().to(baseUrl + "cart.html");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: You can only access '/cart.html' when you are logged in.");
    }

    @Test(priority = 2)
    public void accessCheckoutStepOneWithoutLoginShowsError() {
        String baseUrl = driver.getCurrentUrl();
        driver.navigate().to(baseUrl + "checkout-step-one.html");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: You can only access '/checkout-step-one.html' when you are logged in.");
    }

    @Test(priority = 3)
    public void accessCheckoutStepTwoWithoutLoginShowsError() {
        String baseUrl = driver.getCurrentUrl();
        driver.navigate().to(baseUrl + "checkout-step-two.html");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: You can only access '/checkout-step-two.html' when you are logged in.");
    }

    @Test(priority = 4)
    public void browserBackButtonAfterLogoutDoesNotRestoreSession() {
        loginPage.login("standard_user", "secret_sauce");
        sidebarPage.logout();
        driver.navigate().back();

        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in.");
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
    public void lockedOutUserCannotBypassLoginValidation() {
        String baseUrl = driver.getCurrentUrl();
        loginPage.login("locked_out_user", "secret_sauce");
        driver.navigate().to(baseUrl + "inventory.html");

        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in.");
    }
}
package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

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
    public void lockedOutUserWithWrongPassword() {
        loginPage.login("locked_out_user", "wrong_password");
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 4)
    public void validLoginAfterLockedOutUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());

        driver.navigate().refresh();
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test(priority = 5)
    public void errorUserLastNameBug() {
        loginPage.login("error_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        Assert.assertEquals(checkoutStepOnePage.getLastNameField().getAttribute("value"), "");
    }

    @Test(priority = 6)
    public void visualUserCartBug() {
        loginPage.login("visual_user", "secret_sauce");
        String cartContainerClass = inventoryPage.getCartContainer().getAttribute("class");
        Assert.assertTrue(cartContainerClass.contains("visual_failure"));
    }

    @Test(priority = 7)
    public void loginWithEmptyFields() {
        loginPage.login("", "");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Username is required");
    }

    @Test(priority = 8)
    public void loginWithEmptyPassword() {
        loginPage.login("standard_user", "");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Password is required");
    }
}

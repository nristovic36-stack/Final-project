package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests for Login authentication, validation errors, and special user behaviors
public class LoginTest extends BaseTest {

    // Navigate to Login page before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
    }

    // TC_01: Successful login with valid standard_user credentials
    @Test(priority = 1)
    public void validLoginWithStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
        Assert.assertEquals(inventoryPage.getPageTitle().getText(), "Products");
    }

    // TC_02: Login blocked for locked_out_user with appropriate error message
    @Test(priority = 2)
    public void lockedOutUserCannotLogin() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

    // TC_03: Verify generic invalid credentials error when locked_out_user uses wrong password
    @Test(priority = 3)
    public void lockedOutUserWithWrongPassword() {
        loginPage.login("locked_out_user", "wrong_password");
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Username and password do not match any user in this service");
    }

    // TC_04: Verify valid login succeeds after refreshing away locked_out_user error
    @Test(priority = 4)
    public void validLoginAfterLockedOutUser() {
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(loginPage.getErrorMessage().isDisplayed());

        driver.navigate().refresh();
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    // TC_07 / BUG-12: Known issue - Last Name field ignores keyboard input for error_user
    @Test(priority = 5)
    public void errorUserLastNameBug() {
        loginPage.login("error_user", "secret_sauce");
        inventoryPage.addBackpackToCart();
        inventoryPage.clickCartIcon();
        cartPage.clickCheckout();
        checkoutStepOnePage.fillCustomerInfo("Marko", "Petrovic", "11000");
        Assert.assertEquals(checkoutStepOnePage.getLastNameField().getAttribute("value"), "");
    }

    // TC_08 / BUG-15: Known issue - Misaligned cart icon (visual_failure class) for visual_user
    @Test(priority = 6)
    public void visualUserCartBug() {
        loginPage.login("visual_user", "secret_sauce");
        String cartContainerClass = inventoryPage.getCartContainer().getAttribute("class");
        Assert.assertTrue(cartContainerClass.contains("visual_failure"));
    }

    // TC_09: Verify required field error when both Username and Password are empty
    @Test(priority = 7)
    public void loginWithEmptyFields() {
        loginPage.login("", "");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Username is required");
    }

    // TC_10: Verify required password error when Password field is empty
    @Test(priority = 8)
    public void loginWithEmptyPassword() {
        loginPage.login("standard_user", "");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Password is required");
    }
}

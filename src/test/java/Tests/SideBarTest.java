package Tests;

import Base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests for Sidebar menu navigation, Reset App State, and user-specific menu behaviors
public class SideBarTest extends BaseTest {

    // Log in as standard_user and clear cart before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    // TC_60: Open and close the burger sidebar menu
    @Test(priority = 1)
    public void openAndCloseSidebarMenu() {
        sidebarPage.openSidebar();
        wait.until(ExpectedConditions.visibilityOf(sidebarPage.getLogoutLink()));
        Assert.assertTrue(sidebarPage.getLogoutLink().isDisplayed());
        sidebarPage.closeSidebar();
    }

    // TC_61: Verify 'All Items' link navigates back to Inventory page
    @Test(priority = 2)
    public void verifyAllItemsLink() {
        inventoryPage.clickBackpack();
        sidebarPage.clickAllItems();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    // TC_62: Verify 'About' link redirects to saucelabs.com
    @Test(priority = 3)
    public void verifyAboutLink() {
        sidebarPage.clickAbout();
        wait.until(ExpectedConditions.urlContains("saucelabs.com"));
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
    }

    // TC_63 / BUG-02: Reset App State clears cart (page refresh is required for button labels to reset)
    @Test(priority = 4)
    public void verifyResetAppStateLink() {
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        sidebarPage.resetAppState();
        driver.navigate().refresh();
        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
    }

    // TC_64: Verify 'Logout' link in sidebar logs out the user
    @Test(priority = 5)
    public void verifyLogoutLink() {
        sidebarPage.logout();
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
    }

    // TC_70 / BUG-09: Known issue - 'About' link leads to 404 error page for problem_user
    @Test(priority = 6)
    public void verifyAboutLinkWithProblemUser() {
        sidebarPage.logout();
        loginPage.login("problem_user", "secret_sauce");

        sidebarPage.clickAbout();
        wait.until(ExpectedConditions.urlContains("saucelabs.com"));
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/error/404"));
    }

    // TC_71: Verify Reset App State behavior for error_user
    @Test(priority = 7)
    public void verifyResetAppStateWithErrorUser() {
        sidebarPage.logout();
        loginPage.login("error_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        sidebarPage.resetAppState();
        driver.navigate().refresh();

        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
    }

    // TC_72: Verify sidebar logout flow for performance_glitch_user
    @Test(priority = 8)
    public void verifyLogoutWithPerformanceGlitchUser() {
        sidebarPage.logout();
        loginPage.login("performance_glitch_user", "secret_sauce");

        sidebarPage.logout();
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
    }

    // TC_73: Verify 'All Items' sidebar link for visual_user
    @Test(priority = 9)
    public void verifyAllItemsLinkWithVisualUser() {
        sidebarPage.logout();
        loginPage.login("visual_user", "secret_sauce");

        inventoryPage.clickBackpack();
        sidebarPage.clickAllItems();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    // TC_74: Verify locked_out_user cannot log in after logout
    @Test(priority = 10)
    public void loginWithLockedOutUser() {
        sidebarPage.logout();
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Sorry, this user has been locked out.");
    }

}

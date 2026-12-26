package Tests;

import Base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SideBarTest extends BaseTest {


    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://saucedemo.com");
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.removeAllProducts();
    }

    @Test(priority = 1)
    public void openAndCloseSidebarMenu() {
        sidebarPage.openSidebar();
        wait.until(ExpectedConditions.visibilityOf(sidebarPage.getLogoutLink()));
        Assert.assertTrue(sidebarPage.getLogoutLink().isDisplayed());
        sidebarPage.closeSidebar();
    }

    @Test(priority = 2)
    public void verifyAllItemsLink() {
        inventoryPage.clickBackpack();
        sidebarPage.clickAllItems();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test(priority = 3)
    public void verifyAboutLink() {
        sidebarPage.clickAbout();
        wait.until(ExpectedConditions.urlContains("saucelabs.com"));
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
    }

    @Test(priority = 4)
    public void verifyResetAppStateLink() {
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadge().getText(), "1");

        sidebarPage.resetAppState();
        driver.navigate().refresh();
        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
    }

    @Test(priority = 5)
    public void verifyLogoutLink() {
        sidebarPage.logout();
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
    }

    @Test(priority = 6)
    public void verifyAboutLinkWithProblemUser() {
        sidebarPage.logout();
        loginPage.login("problem_user", "secret_sauce");

        sidebarPage.clickAbout();
        wait.until(ExpectedConditions.urlContains("saucelabs.com"));
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/error/404"));
    }

    @Test(priority = 7)
    public void verifyResetAppStateWithErrorUser() {
        sidebarPage.logout();
        loginPage.login("error_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        sidebarPage.resetAppState();
        driver.navigate().refresh();

        Assert.assertEquals(inventoryPage.getAllRemoveButtons().size(), 0);
    }

    @Test(priority = 8)
    public void verifyLogoutWithPerformanceGlitchUser() {
        sidebarPage.logout();
        loginPage.login("performance_glitch_user", "secret_sauce");

        sidebarPage.logout();
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
    }

    @Test(priority = 9)
    public void verifyAllItemsLinkWithVisualUser() {
        sidebarPage.logout();
        loginPage.login("visual_user", "secret_sauce");

        inventoryPage.clickBackpack();
        sidebarPage.clickAllItems();
        Assert.assertTrue(driver.getCurrentUrl().endsWith("/inventory.html"));
    }

    @Test(priority = 10)
    public void loginWithLockedOutUser() {
        sidebarPage.logout();
        loginPage.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(driver.getCurrentUrl().endsWith(".com/"));
        Assert.assertEquals(loginPage.getErrorMessage().getText(),
                "Epic sadface: Sorry, this user has been locked out.");
    }




}
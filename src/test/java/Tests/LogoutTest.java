package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

// Tests verifying Logout functionality across all active user types
public class LogoutTest extends BaseTest {

    // Navigate to Login page before each test
    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://www.saucedemo.com/");
    }

    // TC_55: Verify logout redirects standard_user back to Login page
    @Test(priority = 1)
    public void logoutWithStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    // TC_56: Verify logout redirects problem_user back to Login page
    @Test(priority = 2)
    public void logoutWithProblemUser() {
        loginPage.login("problem_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    // TC_57: Verify logout redirects performance_glitch_user back to Login page
    @Test(priority = 3)
    public void logoutWithPerformanceGlitchUser() {
        loginPage.login("performance_glitch_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    // TC_58: Verify logout redirects error_user back to Login page
    @Test(priority = 4)
    public void logoutWithErrorUser() {
        loginPage.login("error_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    // TC_59: Verify logout redirects visual_user back to Login page
    @Test(priority = 5)
    public void logoutWithVisualUser() {
        loginPage.login("visual_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }
}

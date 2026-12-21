package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp() {
        driver.navigate().to("https://www.saucedemo.com/");
    }

    @Test(priority = 1)
    public void logoutWithStandardUser() {
        loginPage.login("standard_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    @Test(priority = 2)
    public void logoutWithProblemUser() {
        loginPage.login("problem_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    @Test(priority = 3)
    public void logoutWithPerformanceGlitchUser() {
        loginPage.login("performance_glitch_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    @Test(priority = 4)
    public void logoutWithErrorUser() {
        loginPage.login("error_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }

    @Test(priority = 5)
    public void logoutWithVisualUser() {
        loginPage.login("visual_user", "secret_sauce");
        sidebarPage.logout();

        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        Assert.assertTrue(loginPage.getLoginButton().isDisplayed());
    }
}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

// Page Object class for the Burger / Sidebar navigation menu
public class SidebarPage {
    public WebDriver driver;
    public WebDriverWait wait;

    public SidebarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Elements
    public WebElement getBurgerMenuButton() {
        return driver.findElement(By.id("react-burger-menu-btn"));
    }

    public WebElement getCloseMenuButton() {
        return driver.findElement(By.id("react-burger-cross-btn"));
    }

    public WebElement getAllItemsLink() {
        return driver.findElement(By.id("inventory_sidebar_link"));
    }

    public WebElement getAboutLink() {
        return driver.findElement(By.id("about_sidebar_link"));
    }

    public WebElement getLogoutLink() {
        return driver.findElement(By.id("logout_sidebar_link"));
    }

    public WebElement getResetAppStateLink() {
        return driver.findElement(By.id("reset_sidebar_link"));
    }

    // Actions (explicit waits are used because the sidebar menu slides open with animation)
    public void openSidebar() {
        wait.until(ExpectedConditions.elementToBeClickable(getBurgerMenuButton())).click();
    }

    public void closeSidebar() {
        wait.until(ExpectedConditions.elementToBeClickable(getCloseMenuButton())).click();
    }

    public void clickAllItems() {
        openSidebar();
        wait.until(ExpectedConditions.elementToBeClickable(getAllItemsLink())).click();
    }

    public void clickAbout() {
        openSidebar();
        wait.until(ExpectedConditions.elementToBeClickable(getAboutLink())).click();
    }

    public void logout() {
        openSidebar();
        wait.until(ExpectedConditions.elementToBeClickable(getLogoutLink())).click();
    }

    public void resetAppState() {
        openSidebar();
        wait.until(ExpectedConditions.elementToBeClickable(getResetAppStateLink())).click();
    }
}

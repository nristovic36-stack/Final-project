package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SidebarPage {
    public WebDriver driver;
    public WebDriverWait wait;

    public SidebarPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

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

    public void openSidebar() {
        WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", menuBtn);
    }

    public void closeSidebar() {
        WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("react-burger-cross-btn")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);
    }

    public void clickAllItems() {
        openSidebar();
        WebElement allItems = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inventory_sidebar_link")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", allItems);
    }

    public void clickAbout() {
        openSidebar();
        WebElement about = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("about_sidebar_link")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", about);
    }

    public void logout() {
        openSidebar();
        WebElement logoutBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutBtn);
    }

    public void resetAppState() {
        openSidebar();
        WebElement resetBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("reset_sidebar_link")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", resetBtn);
    }
}

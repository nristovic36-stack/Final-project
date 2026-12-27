package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

// Page Object class for Checkout Step Two / Overview (/checkout-step-two.html)
public class CheckoutStepTwoPage {
    public WebDriver driver;

    public CheckoutStepTwoPage(WebDriver driver) {
        this.driver = driver;
    }

    // Elements
    public WebElement getPageTitle() {
        return driver.findElement(By.className("title"));
    }

    public List<WebElement> getSummaryItems() {
        return driver.findElements(By.className("cart_item"));
    }

    public WebElement getPaymentInfoValue() {
        return driver.findElement(By.cssSelector("div[data-test='payment-info-value']"));
    }

    public WebElement getShippingInfoValue() {
        return driver.findElement(By.cssSelector("div[data-test='shipping-info-value']"));
    }

    public WebElement getItemTotalLabel() {
        return driver.findElement(By.className("summary_subtotal_label"));
    }

    public WebElement getTaxLabel() {
        return driver.findElement(By.className("summary_tax_label"));
    }

    public WebElement getTotalLabel() {
        return driver.findElement(By.className("summary_total_label"));
    }

    public WebElement getFinishButton() {
        return driver.findElement(By.id("finish"));
    }

    public WebElement getCancelButton() {
        return driver.findElement(By.id("cancel"));
    }

    // Actions
    public void clickFinish() {
        getFinishButton().click();
    }

    // Waits for Step Two URL and clickable Cancel button before clicking
    public void clickCancel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/checkout-step-two.html"));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("cancel"))).click();
    }
}

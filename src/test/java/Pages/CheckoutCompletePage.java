package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Page Object class for the Order Confirmation page (/checkout-complete.html)
public class CheckoutCompletePage {
    public WebDriver driver;

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    // Elements
    public WebElement getPageTitle() {
        return driver.findElement(By.className("title"));
    }

    public WebElement getPonyExpressImage() {
        return driver.findElement(By.className("pony_express"));
    }

    public WebElement getCompleteHeader() {
        return driver.findElement(By.className("complete-header"));
    }

    public WebElement getCompleteText() {
        return driver.findElement(By.className("complete-text"));
    }

    public WebElement getBackHomeButton() {
        return driver.findElement(By.id("back-to-products"));
    }

    // Actions
    public void clickBackHome() {
        getBackHomeButton().click();
    }


}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

// Page Object class for Checkout Step One (/checkout-step-one.html)
public class CheckoutStepOnePage {
    public WebDriver driver;

    public CheckoutStepOnePage(WebDriver driver) {
        this.driver = driver;
    }

    // Elements
    public WebElement getPageTitle() {
        return driver.findElement(By.className("title"));
    }

    public WebElement getFirstNameField() {
        return driver.findElement(By.id("first-name"));
    }

    public WebElement getLastNameField() {
        return driver.findElement(By.id("last-name"));
    }

    public WebElement getPostalCodeField() {
        return driver.findElement(By.id("postal-code"));
    }

    public WebElement getContinueButton() {
        return driver.findElement(By.id("continue"));
    }

    public WebElement getCancelButton() {
        return driver.findElement(By.id("cancel"));
    }

    public WebElement getErrorMessage() {
        return driver.findElement(By.cssSelector("h3[data-test='error']"));
    }

    public WebElement getErrorCloseButton() {
        return driver.findElement(By.className("error-button"));
    }

    // Actions
    public void enterFirstName(String firstName) {
        getFirstNameField().clear();
        getFirstNameField().sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        getLastNameField().clear();
        getLastNameField().sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {
        getPostalCodeField().clear();
        getPostalCodeField().sendKeys(postalCode);
    }

    // Helper method to fill all customer info fields at once
    public void fillCustomerInfo(String firstName, String lastName, String postalCode) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void clickContinue() {
        getContinueButton().click();
    }

    public void clickCancel() {
        getCancelButton().click();
    }

    public void closeErrorMessage() {
        getErrorCloseButton().click();
    }





}

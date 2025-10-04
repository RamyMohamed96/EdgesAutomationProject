package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private WebDriver driver;

    private By addressDetails = By.xpath("//h2[contains(text(),'Address Details')]");
    private By placeOrderButton = By.xpath("//a[contains(text(),'Place Order')]");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getAddressDetails() {
        return driver.findElement(addressDetails).getText();
    }

    public void clickPlaceOrder() {
        driver.findElement(placeOrderButton).click();
    }
}

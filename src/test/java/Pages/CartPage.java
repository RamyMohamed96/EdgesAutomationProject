package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By proceedToCheckoutButton = By.xpath("//a[contains(text(),'Proceed To Checkout')]");
    private By productQuantity = By.xpath("//button[@class='disabled']");
    private By removeProductButton = By.className("cart_quantity_delete");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickProceedToCheckout() {
        driver.findElement(proceedToCheckoutButton).click();
    }

    public String getProductQuantity() {
        return driver.findElement(productQuantity).getText();
    }

    public void removeProductFromCart() {
        driver.findElement(removeProductButton).click();
    }
}

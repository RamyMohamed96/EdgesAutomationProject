package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    // Locators
    private By signupLoginButton = By.xpath("//a[contains(text(),'Signup / Login')]");
    private By productsButton = By.xpath("//a[contains(text(),'Products')]");
    private By contactUsButton = By.xpath("//a[contains(text(),'Contact us')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSignupLogin() {
        driver.findElement(signupLoginButton).click();
    }

    public void clickProducts() {
        driver.findElement(productsButton).click();
    }

    public void clickContactUs() {
        driver.findElement(contactUsButton).click();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountCreatedPage {
    private WebDriver driver;

    private By accountCreatedMsg = By.xpath("//b[contains(text(),'Account Created!')]");
    private By continueButton = By.xpath("//a[@data-qa='continue-button']");

    public AccountCreatedPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getAccountCreatedMsg() {
        return driver.findElement(accountCreatedMsg).getText();
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }
}

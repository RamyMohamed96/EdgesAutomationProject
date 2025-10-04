package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasesPage {
    private WebDriver driver;

    private By testCasesHeader = By.xpath("//h2[contains(text(),'Test Cases')]");

    public TestCasesPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeaderText() {
        return driver.findElement(testCasesHeader).getText();
    }
}

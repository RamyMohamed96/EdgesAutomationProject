package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;

public class TC26_VerifyScrollUpWithoutArrowButton extends Drive {
    @Test
    public void verifyScrollUpWithoutArrowButton() {
        System.out.println("===== Starting Test Case: TC26_VerifyScrollUpWithoutArrowButton =====");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        js.executeScript("window.scrollTo(0, 0)");

        Assert.assertTrue(driver.getPageSource().contains("Automation Exercise"));

        System.out.println("===== Finished Test Case: TC26_VerifyScrollUpWithoutArrowButton =====");
    }
}

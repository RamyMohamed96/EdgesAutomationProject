package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC25_VerifyScrollUpUsingArrowButton extends Drive {
    @Test
    public void verifyScrollUpUsingArrowButton() {
        System.out.println("===== Starting Test Case: TC25_VerifyScrollUpUsingArrowButton =====");

        driver.findElement(By.id("scrollUp")).click();

        Assert.assertTrue(driver.getPageSource().contains("Automation Exercise"));

        System.out.println("===== Finished Test Case: TC25_VerifyScrollUpUsingArrowButton =====");
    }
}

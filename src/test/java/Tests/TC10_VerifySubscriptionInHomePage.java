package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC10_VerifySubscriptionInHomePage extends Drive {
    @Test
    public void verifySubscriptionInHomePage() {
        System.out.println("===== Starting Test Case: TC10_VerifySubscriptionInHomePage =====");

        driver.findElement(By.id("susbscribe_email")).sendKeys("test@test.com");
        driver.findElement(By.id("subscribe")).click();

        Assert.assertTrue(driver.getPageSource().contains("You have been successfully subscribed!"));

        System.out.println("===== Finished Test Case: TC10_VerifySubscriptionInHomePage =====");
    }
}

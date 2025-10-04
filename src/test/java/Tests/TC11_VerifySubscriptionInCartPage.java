package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC11_VerifySubscriptionInCartPage extends Drive {
    @Test
    public void verifySubscriptionInCartPage() {
        System.out.println("===== Starting Test Case: TC11_VerifySubscriptionInCartPage =====");

        driver.findElement(By.xpath("//a[contains(text(),'Cart')]")).click();
        driver.findElement(By.id("susbscribe_email")).sendKeys("test2@test.com");
        driver.findElement(By.id("subscribe")).click();

        Assert.assertTrue(driver.getPageSource().contains("You have been successfully subscribed!"));

        System.out.println("===== Finished Test Case: TC11_VerifySubscriptionInCartPage =====");
    }
}

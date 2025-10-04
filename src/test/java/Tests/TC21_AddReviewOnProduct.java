package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC21_AddReviewOnProduct extends Drive {
    @Test
    public void addReviewOnProduct() {
        System.out.println("===== Starting Test Case: TC21_AddReviewOnProduct =====");

        driver.findElement(By.xpath("//a[contains(text(),'Products')]")).click();
        driver.findElement(By.xpath("(//a[contains(text(),'View Product')])[1]")).click();

        driver.findElement(By.id("name")).sendKeys("Ramy");
        driver.findElement(By.id("email")).sendKeys("ramy@test.com");
        driver.findElement(By.id("review")).sendKeys("Great product!");
        driver.findElement(By.id("button-review")).click();

        Assert.assertTrue(driver.getPageSource().contains("Thank you for your review."));

        System.out.println("===== Finished Test Case: TC21_AddReviewOnProduct =====");
    }
}

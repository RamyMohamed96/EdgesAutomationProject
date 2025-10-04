package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC22_AddToCartFromRecommendedItems extends Drive {
    @Test
    public void addToCartFromRecommendedItems() {
        System.out.println("===== Starting Test Case: TC22_AddToCartFromRecommendedItems =====");

        driver.findElement(By.xpath("//h2[contains(text(),'recommended items')]//following::a[1]")).click();
        driver.findElement(By.xpath("//u[contains(text(),'View Cart')]")).click();

        Assert.assertTrue(driver.getPageSource().contains("Shopping Cart"));

        System.out.println("===== Finished Test Case: TC22_AddToCartFromRecommendedItems =====");
    }
}

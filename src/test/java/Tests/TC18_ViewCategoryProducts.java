package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC18_ViewCategoryProducts extends Drive {
    @Test
    public void viewCategoryProducts() {
        System.out.println("===== Starting Test Case: TC18_ViewCategoryProducts =====");

        driver.findElement(By.xpath("//a[contains(text(),'Women')]")).click();
        Assert.assertTrue(driver.getPageSource().contains("WOMEN"));

        System.out.println("===== Finished Test Case: TC18_ViewCategoryProducts =====");
    }
}

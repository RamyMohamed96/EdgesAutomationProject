package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class TC19_ViewAndCartBrandProducts extends Drive {
    @Test
    public void viewAndCartBrandProducts() {
        System.out.println("===== Starting Test Case: TC19_ViewAndCartBrandProducts =====");

        driver.findElement(By.xpath("//a[contains(text(),'Polo')]")).click();
        Assert.assertTrue(driver.getPageSource().contains("BRAND - POLO PRODUCTS"));

        System.out.println("===== Finished Test Case: TC19_ViewAndCartBrandProducts =====");
    }
}

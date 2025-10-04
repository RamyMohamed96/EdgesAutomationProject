package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;

public class TC12_AddProductsInCart extends Drive {
    @Test
    public void addProductsInCart() {
        System.out.println("===== Starting Test Case: TC12_AddProductsInCart =====");

        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),'Products')]")).click();
        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        Assert.assertTrue(driver.getPageSource().contains("Shopping Cart"));

        System.out.println("===== Finished Test Case: TC12_AddProductsInCart =====");
    }
}

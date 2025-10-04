package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;
import pages.CartPage;

public class TC13_VerifyProductQuantityInCart extends Drive {
    @Test
    public void verifyProductQuantity() {
        System.out.println("===== Starting Test Case: TC13_VerifyProductQuantityInCart =====");

        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),'Products')]")).click();
        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getProductQuantity(), "1");

        System.out.println("===== Finished Test Case: TC13_VerifyProductQuantityInCart =====");
    }
}

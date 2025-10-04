package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductsPage;
import pages.CartPage;

public class TC17_RemoveProductsFromCart extends Drive {
    @Test
    public void removeProductsFromCart() {
        System.out.println("===== Starting Test Case: TC17_RemoveProductsFromCart =====");

        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),'Products')]")).click();
        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.removeProductFromCart();

        Assert.assertTrue(driver.getPageSource().contains("Cart is empty"));

        System.out.println("===== Finished Test Case: TC17_RemoveProductsFromCart =====");
    }
}

package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductsPage;

public class TC09_SearchProduct extends Drive {
    @Test
    public void searchProduct() {
        System.out.println("===== Starting Test Case: TC09_SearchProduct =====");

        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage products = new ProductsPage(driver);
        products.searchProduct("Dress");

        Assert.assertTrue(driver.getPageSource().contains("Dress"));

        System.out.println("===== Finished Test Case: TC09_SearchProduct =====");
    }
}

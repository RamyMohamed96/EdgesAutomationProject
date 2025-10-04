package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProductsPage;

public class TC08_VerifyAllProductsAndProductDetailPage extends Drive {
    @Test
    public void verifyAllProductsAndDetails() {
        System.out.println("===== Starting Test Case: TC08_VerifyAllProductsAndProductDetailPage =====");

        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage products = new ProductsPage(driver);
        products.openFirstProductDetails();

        Assert.assertTrue(driver.getPageSource().contains("Category"));

        System.out.println("===== Finished Test Case: TC08_VerifyAllProductsAndProductDetailPage =====");
    }
}

package tests;

import base.Drive;
import org.testng.annotations.Test;
import pages.*;

public class TC20_SearchProductsAndVerifyCartAfterLogin extends Drive {
    @Test
    public void searchProductsAndVerifyCartAfterLogin() {
        System.out.println("===== Starting Test Case: TC20_SearchProductsAndVerifyCartAfterLogin =====");

        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage products = new ProductsPage(driver);
        products.searchProduct("Dress");
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.clickProceedToCheckout();

        System.out.println("===== Finished Test Case: TC20_SearchProductsAndVerifyCartAfterLogin =====");
    }
}

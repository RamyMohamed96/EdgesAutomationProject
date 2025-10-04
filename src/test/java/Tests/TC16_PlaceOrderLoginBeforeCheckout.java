package tests;

import base.Drive;
import org.testng.annotations.Test;
import pages.*;

public class TC16_PlaceOrderLoginBeforeCheckout extends Drive {
    @Test
    public void placeOrderLoginBeforeCheckout() {
        System.out.println("===== Starting Test Case: TC16_PlaceOrderLoginBeforeCheckout =====");

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage login = new SignupLoginPage(driver);
        login.enterLoginEmail("correctemail@test.com");
        login.enterLoginPassword("12345");
        login.clickLoginButton();

        home.clickProducts();
        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.clickProceedToCheckout();

        System.out.println("===== Finished Test Case: TC16_PlaceOrderLoginBeforeCheckout =====");
    }
}

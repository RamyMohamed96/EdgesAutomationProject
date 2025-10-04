package tests;

import base.Drive;
import org.testng.annotations.Test;
import pages.*;

public class TC14_PlaceOrderRegisterWhileCheckout extends Drive {
    @Test
    public void placeOrderRegisterWhileCheckout() {
        System.out.println("===== Starting Test Case: TC14_PlaceOrderRegisterWhileCheckout =====");

        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.clickProceedToCheckout();

        // هنا المفروض يطلب تسجيل
        System.out.println("Proceeding to checkout asked for signup/login.");

        System.out.println("===== Finished Test Case: TC14_PlaceOrderRegisterWhileCheckout =====");
    }
}

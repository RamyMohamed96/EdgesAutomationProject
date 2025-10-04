package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC23_VerifyAddressDetailsInCheckoutPage extends Drive {
    @Test
    public void verifyAddressDetailsInCheckout() {
        System.out.println("===== Starting Test Case: TC23_VerifyAddressDetailsInCheckoutPage =====");

        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.clickProceedToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        Assert.assertTrue(checkout.getAddressDetails().contains("Address"));

        System.out.println("===== Finished Test Case: TC23_VerifyAddressDetailsInCheckoutPage =====");
    }
}

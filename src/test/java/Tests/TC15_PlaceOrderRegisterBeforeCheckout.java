package tests;

import base.Drive;
import org.testng.annotations.Test;
import pages.*;

public class TC15_PlaceOrderRegisterBeforeCheckout extends Drive {
    @Test
    public void placeOrderRegisterBeforeCheckout() {
        System.out.println("===== Starting Test Case: TC15_PlaceOrderRegisterBeforeCheckout =====");

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage signup = new SignupLoginPage(driver);
        signup.enterSignupName("Ramy");
        signup.enterSignupEmail("ramy" + System.currentTimeMillis() + "@test.com");
        signup.clickSignupButton();

        AccountCreationPage account = new AccountCreationPage(driver);
        account.selectTitleMr();
        account.enterPassword("12345");
        account.enterFirstName("Ramy");
        account.enterLastName("Mohamed");
        account.enterAddress1("Cairo");
        account.enterState("Cairo");
        account.enterCity("Cairo");
        account.enterZipcode("12345");
        account.enterMobileNumber("01000000000");
        account.clickCreateAccount();

        AccountCreatedPage created = new AccountCreatedPage(driver);
        created.clickContinue();

        home.clickProducts();
        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.clickProceedToCheckout();

        System.out.println("===== Finished Test Case: TC15_PlaceOrderRegisterBeforeCheckout =====");
    }
}

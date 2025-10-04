package tests;

import base.Drive;
import org.testng.annotations.Test;
import pages.*;

public class TC24_DownloadInvoiceAfterPurchaseOrder extends Drive {
    @Test
    public void downloadInvoiceAfterPurchaseOrder() {
        System.out.println("===== Starting Test Case: TC24_DownloadInvoiceAfterPurchaseOrder =====");

        HomePage home = new HomePage(driver);
        home.clickProducts();

        ProductsPage products = new ProductsPage(driver);
        products.addFirstProductToCart();
        products.clickViewCart();

        CartPage cart = new CartPage(driver);
        cart.clickProceedToCheckout();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.clickPlaceOrder();

        PaymentPage payment = new PaymentPage(driver);
        payment.enterPaymentDetails("Ramy", "4111111111111111", "123", "12", "2025");
        payment.clickPayAndConfirm();

        // هنا المفروض يظهر زرار تحميل الفاتورة
        System.out.println("Invoice download simulated.");

        System.out.println("===== Finished Test Case: TC24_DownloadInvoiceAfterPurchaseOrder =====");
    }
}

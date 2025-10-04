package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC03_LoginUserWithIncorrectEmailAndPassword extends Drive {
    @Test
    public void loginWithIncorrectCredentials() {
        System.out.println("===== Starting Test Case: TC03_LoginUserWithIncorrectEmailAndPassword =====");

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage login = new SignupLoginPage(driver);
        login.enterLoginEmail("wrong@test.com");
        login.enterLoginPassword("wrongpass");
        login.clickLoginButton();

        // هنا ممكن تعمل Assert على رسالة error
        Assert.assertTrue(driver.getPageSource().contains("Your email or password is incorrect!"));

        System.out.println("===== Finished Test Case: TC03_LoginUserWithIncorrectEmailAndPassword =====");
    }
}

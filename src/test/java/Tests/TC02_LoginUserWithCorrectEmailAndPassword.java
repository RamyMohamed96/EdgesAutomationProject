package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC02_LoginUserWithCorrectEmailAndPassword extends Drive {
    @Test
    public void loginWithCorrectCredentials() {
        System.out.println("===== Starting Test Case: TC02_LoginUserWithCorrectEmailAndPassword =====");

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage login = new SignupLoginPage(driver);
        login.enterLoginEmail("correctemail@test.com"); // حط ايميل متسجل قبل كده
        login.enterLoginPassword("12345");
        login.clickLoginButton();

        Assert.assertTrue(home.getTitle().contains("Automation Exercise"));

        System.out.println("===== Finished Test Case: TC02_LoginUserWithCorrectEmailAndPassword =====");
    }
}

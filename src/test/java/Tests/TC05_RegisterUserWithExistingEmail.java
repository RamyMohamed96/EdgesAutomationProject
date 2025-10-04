package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC05_RegisterUserWithExistingEmail extends Drive {
    @Test
    public void registerUserWithExistingEmail() {
        System.out.println("===== Starting Test Case: TC05_RegisterUserWithExistingEmail =====");

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage signup = new SignupLoginPage(driver);
        signup.enterSignupName("Ramy");
        signup.enterSignupEmail("correctemail@test.com"); // ايميل موجود
        signup.clickSignupButton();

        Assert.assertTrue(driver.getPageSource().contains("Email Address already exist!"));

        System.out.println("===== Finished Test Case: TC05_RegisterUserWithExistingEmail =====");
    }
}

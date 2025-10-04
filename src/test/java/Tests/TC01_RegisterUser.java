package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC01_RegisterUser extends Drive {
    @Test
    public void registerUser() {
        System.out.println("===== Starting Test Case: TC01_RegisterUser =====");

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
        Assert.assertEquals(created.getAccountCreatedMsg(), "ACCOUNT CREATED!");
        created.clickContinue();

        System.out.println("===== Finished Test Case: TC01_RegisterUser =====");
    }
}

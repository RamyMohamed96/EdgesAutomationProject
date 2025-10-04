package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class TC04_LogoutUser extends Drive {
    @Test
    public void logoutUser() {
        System.out.println("===== Starting Test Case: TC04_LogoutUser =====");

        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        SignupLoginPage login = new SignupLoginPage(driver);
        login.enterLoginEmail("correctemail@test.com");
        login.enterLoginPassword("12345");
        login.clickLoginButton();

        Assert.assertTrue(home.getTitle().contains("Automation Exercise"));

        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),'Logout')]")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));

        System.out.println("===== Finished Test Case: TC04_LogoutUser =====");
    }
}

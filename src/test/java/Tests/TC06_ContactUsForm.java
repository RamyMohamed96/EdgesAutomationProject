package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactUsPage;
import pages.HomePage;

public class TC06_ContactUsForm extends Drive {
    @Test
    public void contactUsForm() {
        System.out.println("===== Starting Test Case: TC06_ContactUsForm =====");

        HomePage home = new HomePage(driver);
        home.clickContactUs();

        ContactUsPage contact = new ContactUsPage(driver);
        contact.enterName("Ramy");
        contact.enterEmail("ramy@test.com");
        contact.enterSubject("Test Subject");
        contact.enterMessage("Test Message");
        contact.uploadFile("C:\\Users\\Public\\test.txt");
        contact.clickSubmit();

        Assert.assertTrue(driver.getPageSource().contains("Success!"));

        System.out.println("===== Finished Test Case: TC06_ContactUsForm =====");
    }
}

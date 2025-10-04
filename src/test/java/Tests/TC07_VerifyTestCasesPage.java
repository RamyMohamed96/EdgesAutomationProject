package tests;

import base.Drive;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.TestCasesPage;

public class TC07_VerifyTestCasesPage extends Drive {
    @Test
    public void verifyTestCasesPage() {
        System.out.println("===== Starting Test Case: TC07_VerifyTestCasesPage =====");

        driver.findElement(org.openqa.selenium.By.xpath("//a[contains(text(),'Test Cases')]")).click();

        TestCasesPage tcPage = new TestCasesPage(driver);
        Assert.assertEquals(tcPage.getHeaderText(), "TEST CASES");

        System.out.println("===== Finished Test Case: TC07_VerifyTestCasesPage =====");
    }
}

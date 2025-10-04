package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class Drive {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Silent mode + setup ChromeDriver
WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        // implicit wait 10s
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // open main site
        driver.get("https://automationexercise.com/");
        System.out.println("===== Browser opened at AutomationExercise home page =====");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("===== Browser closed =====");
        }
    }
}

package mini_project;

import java.io.File;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class navigation_cmd {

    static WebDriver driver;

    @Test
    public void navigationCommands() {
        try {
            System.out.println("Navigation Features:");
            System.out.println("Back Button\nForward Button\nRefresh Button\nAddress Bar / URL Navigation");
            System.out.println("================================================");

            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            // Navigation sequence
            driver.get("https://www.google.com");
            driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
            Thread.sleep(3000);
            driver.navigate().back();
            Thread.sleep(3000);
            driver.navigate().forward();
            Thread.sleep(3000);
            driver.navigate().refresh();

            driver.navigate().to("https://www.orangehrm.com/");
            Thread.sleep(3000);

            // Initialize Page Factory Object
            OrangeHRMPage hrmPage = new OrangeHRMPage(driver);

            hrmPage.clickContactSales();
            hrmPage.handleCookies();
            
            hrmPage.fillContactForm(
                "Vikram Rathode", 
                "rathodeitsolutions.test@test.com", 
                "1234567890", 
                "Fresher", 
                "11-50", 
                "Test Company", 
                "India"
            );

            takeScreenshot("Without_Message");

            hrmPage.enterComment("Interested in OrangeHRM services");

            takeScreenshot("With_Message");

            Thread.sleep(8000);
            driver.quit();
            System.out.println("Execution completed successfully");

        } catch (Exception e) {
            e.printStackTrace();
            if (driver != null) driver.quit();
        }
    }

    public static void takeScreenshot(String fileName) throws Exception {
        File folder = new File("ScreenShots");
        if (!folder.exists()) folder.mkdir();

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src, new File("ScreenShots/" + fileName + ".png"));
    }
}
package automationProject;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DDT {

    public static WebDriver driver;
    WebDriverWait wait;
    static int totalTests = 0;
    static int passedTests = 0;
    static int failedTests = 0;

    // -------------------- Setup --------------------
    @BeforeClass
    public void setup() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

 

    // -------------------- Data Provider --------------------
    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"sruthi@kran.co.in", "Parsru@123"},
            {"invaliduser@test.com", "wrongpass"},
            {"", ""}
        };
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        totalTests++;
        driver.get("https://galaxy.kran.co.in/");

        System.out.println("🔹 Trying login with: " + username + " | " + password);

        driver.findElement(By.id("un")).clear();
        driver.findElement(By.id("un")).sendKeys(username);

        driver.findElement(By.id("pw")).clear();
        driver.findElement(By.id("pw")).sendKeys(password);

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        // Validation logic
        try {
            String title = driver.getTitle();
            if (title.contains("Galaxy")) {
                passedTests++;
                System.out.println("✅ Login Passed for: " + username);
            } else {
                failedTests++;
                System.out.println("❌ Login Failed for: " + username);
            }
        } catch (Exception e) {
            failedTests++;
            System.out.println("❌ Exception during login for: " + username);
        }
    
    }

    // -------------------- Teardown --------------------
    @AfterClass
    public void tearDown() {
        driver.quit();
//        System.out.println("\n===============================================");
//        System.out.println("              TEST EXECUTION SUMMARY");
//        System.out.println("===============================================");
//        System.out.println("Total tests run: " + totalTests);
//        System.out.println("Passes: " + passedTests);
//        System.out.println("Failures: " + failedTests);
//        System.out.println("===============================================");
    }
}





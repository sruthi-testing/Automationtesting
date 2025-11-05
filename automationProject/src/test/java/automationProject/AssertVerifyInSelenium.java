import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.Test;

public class AssertVerifyInSelenium {
    WebDriver driver;

    @Test
    public void testLoginPage() {
        driver = new ChromeDriver();
        driver.get("https://example.com/login");

        String pageTitle = driver.getTitle();

        // Hard Assert
        Assert.assertEquals(pageTitle, "Login Page", "Page title not matching!");

        // Soft Assert
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(driver.getPageSource().contains("Username"), "Username field not found");
        softAssert.assertTrue(driver.getPageSource().contains("Password"), "Password field not found");

        softAssert.assertAll();
        driver.quit();
    }
}


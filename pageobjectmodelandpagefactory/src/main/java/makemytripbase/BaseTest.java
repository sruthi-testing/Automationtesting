package makemytripbase;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager; // optional but recommended

public class BaseTest {

    public static Properties config;
    public static WebDriver driver;

    // Initialize WebDriver
    public void driverInitialization() {
        WebDriverManager.chromedriver().setup(); // Automatically sets up the ChromeDriver
        driver = new ChromeDriver();
        driver.get(config.getProperty("URL"));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Integer.parseInt(config.getProperty("PageloadTime"))));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
      
    }

    // Read configuration file
    public void readPropertyFile() throws IOException {
        config = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\property\\config.properties");
        config.load(fis);
    }
}

package automationProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ImplicitWaitExampleTest {
  @Test
  public void f() {


	    
	        // Initialize WebDriver
	        WebDriver driver = new ChromeDriver();

	        // Maximize the browser window
	        driver.manage().window().maximize();

	        // Navigate to URL
	        driver.get("https://demo.automationtesting.in/Frames.html");

	        // Create WebDriverWait object (Explicit Wait)
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Wait for frame to be available and switch into it
	        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.xpath("//iframe[@id='singleframe']")));

	        // Now we are inside the frame
	        WebElement inputBox = driver.findElement(By.xpath("//input[@type='text']"));
	        inputBox.sendKeys("Hello Frame!");

	        // Switch back to main page
	        driver.switchTo().defaultContent();

	        // Close the browser
	        driver.quit();
	    }

	  
  
}

package automationProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class1 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();//setup chrome driver
		
		//WebDriverManager.firefoxdriver().setup();//setup firefox driver
		
		//WebDriverManager.edgedriver().setup();//setup edge driver
		
		WebDriver driver=new ChromeDriver();//create a new instance of chrome browser
		
		driver.manage().window().maximize();
		
		driver.get("https://practicetestautomation.com/practice-test-login/");//navigate to site
		
		WebElement username= driver.findElement(By.id("username"));//locate username field
		
		WebElement password= driver.findElement(By.id("password"));//locate password field
		
		WebElement loginButton= driver.findElement(By.id("submit"));//locate login button
		
		username.sendKeys("student");
		
		password.sendKeys("Password123");
		
		loginButton.click();
		driver.close();
		
		

	}

}

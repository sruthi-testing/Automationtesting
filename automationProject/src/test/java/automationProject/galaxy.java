package automationProject;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class galaxy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriverManager.chromedriver().setup();//setup chrome driver
		
		//WebDriverManager.firefoxdriver().setup();//setup firefox driver
		
		//WebDriverManager.edgedriver().setup();//setup edge driver
		
		WebDriver driver=new ChromeDriver();//create a new instance of chrome browser
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https:/galaxy.kran.co.in/");//navigate to site
		
		WebElement username= driver.findElement(By.name("username"));//locate username field
		
		WebElement password= driver.findElement(By.name("password"));//locate password field
		
		WebElement loginButton= driver.findElement(By.linkText("Login"));//locate login button
		
		username.sendKeys("sruthi@kran.co.in");
		
		password.sendKeys("parsru@123");
		
		loginButton.click();
		
		

	}

}

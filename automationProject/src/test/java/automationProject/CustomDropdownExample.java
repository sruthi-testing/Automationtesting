package automationProject;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class CustomDropdownExample {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Register.html");

        // Click dropdown to open options
        driver.findElement(By.id("Skills")).click();

        // Get all dropdown options
        List<WebElement> options = driver.findElements(By.xpath("//select[@id='Skills']/option"));

        // Iterate through options and select "Java"
        for (WebElement option : options) {
            if (option.getText().equals("Java")) {
                option.click();
                System.out.println("succecc");
                break;
                
            }
        }

        driver.quit();
    }
}

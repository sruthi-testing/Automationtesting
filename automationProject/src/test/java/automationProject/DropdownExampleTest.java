package automationProject;

import org.testng.annotations.Test;
package automationProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DropdownExampleTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        // Launch browser and open URL
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demoqa.com/select-menu");
    }

    @Test
    public void testDropdownSelection() {
        // Locate the dropdown element
        WebElement dropdownElement = driver.findElement(By.id("oldSelectMenu"));

        // Create Select class instance
        Select colorDropdown = new Select(dropdownElement);

        // Select by visible text
        colorDropdown.selectByVisibleText("Yellow");

        // Select by value attribute
        colorDropdown.selectByValue("4");

        // Select by index (starts from 0)
        colorDropdown.selectByIndex(3);

        // Get selected option
        WebElement selected = colorDropdown.getFirstSelectedOption();
        System.out.println("Selected option: " + selected.getText());
    }

    @AfterMethod
    public void tearDown() {
        // Close the browser
        driver.quit();
    }
}

package automationProject;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/select-menu");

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

        driver.quit();
    }
}

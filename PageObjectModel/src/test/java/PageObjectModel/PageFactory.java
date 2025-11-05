package PageObjectModel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageFactory {
	
	WebDriver driver;

    // ====== Locators ======
    By username = By.id("username");
    By password = By.id("password");
    By loginBtn = By.id("submit");

    // Constructor
    public PageFactory(WebDriver driver) {
        this.driver = driver;
    }

    // ====== Page Actions ======
    public void enterUsername(String uname) {
        driver.findElement(username).sendKeys(uname);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickLogin() {
        driver.findElement(loginBtn).click();
    }

    public void login(String uname, String pwd) {
        enterUsername(uname);
        enterPassword(pwd);
        clickLogin();
    }
   

}

package makemytrippages;

import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import makemytripUtil.TestUtil;
import makemytripbase.BaseTest;

public class Homepage extends BaseTest {

    @FindBy(xpath = "//span[@data-cy='closeModal' and @class='commonModal__close']")
    WebElement closeBtn;

    @FindBy(xpath = "//span[text()='Flights']")
    WebElement flightMenu;

    @FindBy(xpath = "//li[text()='Round Trip']")
    WebElement RoundTriptMenu;

    @FindBy(xpath = "//input[@id='fromCity']")
    WebElement FromcityDropdown;

    @FindBy(xpath = "//input[@placeholder='From']")
    WebElement FromcitySearchbox;
    
   
    @FindBy(xpath = "//input[@placeholder='To']")
    WebElement TocitySearchbox;

    @FindBy(xpath = "(//div[contains(@class, 'dateField' )][1]")
    WebElement departuredatedropdown;

    @FindBy(xpath = "(//div[contains(@class, 'dateField' )][2]")
    WebElement returndatedatedropdown;

    // ✅ Fixed typo: aria-disabled
    String departuredate = "//div[@aria-label='%replace%' and @aria-disabled='false']";
    String returndate = "//div[@aria-label='%replace%' and @aria-disabled='false']";

    @FindBy(xpath = "//a[contains(@class,'widgetSearchBtn') and contains(text(),'Search')]")
    WebElement searchbtn;

    public Homepage() {
        super();
        PageFactory.initElements(driver, this);
    }

    public void closePopup() {
        try {
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("Close button not found or already closed");
        }
    }

    public void selectflightMenu() {
        flightMenu.click();
    }

    public void selectRoundTriptMenu() {
        RoundTriptMenu.click();
    }

    public void enterDepartureCity() {
        FromcityDropdown.click();
        FromcitySearchbox.sendKeys(config.getProperty("From"));
    
        FromcitySearchbox.sendKeys(Keys.TAB);
    }

    public void enterreturnCity() {
        System.out.println("Entering return city...");
       // TocityDropdown.click();

        TocitySearchbox.sendKeys(config.getProperty("To"));
        TocitySearchbox.sendKeys(Keys.TAB);

        // ✅ Handle new popup/tab if MakeMyTrip opens it
//        String mainWindow = driver.getWindowHandle();
//        for (String handle : driver.getWindowHandles()) {
//            if (!handle.equals(mainWindow)) {
//                driver.switchTo().window(handle);
//               // driver.close();
//                driver.switchTo().window(mainWindow);
//            }
//           
//        }
    }

    public void enterDepartureDate() {
        departuredatedropdown.click();
        TestUtil date = TestUtil.getCurrentDateAndReturnDate();
        driver.findElement(TestUtil.customXpath(departuredate, date.departureDate)).click();
    }

    public void enterReturnDate() {
        returndatedatedropdown.click();
        TestUtil date = TestUtil.getCurrentDateAndReturnDate();
        driver.findElement(TestUtil.customXpath(returndate, date.returnDate)).click();
    }

    public void searchbutton() {
        searchbtn.click();
    }
}

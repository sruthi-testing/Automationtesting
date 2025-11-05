package automationProject;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Testng {

    public static WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login once before all tests
        driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");
        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys("admin");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    // ==================== LOGIN TEST ====================
   @Test(priority = 1)
    public void loginTest() {
        String actualTitle = driver.getTitle();
        if (actualTitle.contains("Dashboard") && actualTitle.contains("nopCommerce administration")) {
            System.out.println("✅ Page title looks correct: " + actualTitle);
        } else {
            System.out.println("❌ Page title is incorrect: " + actualTitle);
        }
    }

    // ==================== VERIFY SALES -> ORDERS ====================
    @Test(priority = 2)
    public void navigateSalesOrdersTest() {
        WebElement salesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='#']//p[contains(text(),'Sales')]")));
        salesBtn.click();

        WebElement ordersBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/Admin/Order/List']//p[normalize-space()='Orders']")));
        ordersBtn.click();

        System.out.println("✅ Navigated to Sales -> Orders page successfully");
    }

 // ==================== VERIFY WAREHOUSE DROPDOWN ====================
    @Test(priority = 3)
    public void verifyWarehouseDropdownTest() {
    	 WebElement dropdown = driver.findElement(By.id("WarehouseId"));
	      
	      // Create Select object
	      Select select = new Select(dropdown);
	      
	      // Get all dropdown options
	      List<WebElement> options = select.getOptions();
	      
	      // Extract text from each option
	      List<String> actualValues = new ArrayList<>();
	      
	      for(WebElement option : options) {
	          actualValues.add(option.getText().trim());
	      }
	      
	      // Expected values
	      List<String> expectedValues = Arrays.asList(
	          "All",
	          "Warehouse 1 (New York)",
	          "Warehouse 2 (Los Angeles)"
	      );
	      
	      // Verify lists are equal
	      for (String expected : expectedValues) {
	    	    boolean matchFound = actualValues.stream().anyMatch(val -> val.contains(expected));
	    	    if (matchFound) {
	    	        System.out.println("✅ " + expected + " is present in the dropdown");
	    	    } else {
	    	        System.out.println("❌ " + expected + " is missing!");
	    	    }
	      }
    }


    
 // ==================== ADD NEW CUSTOMER ====================
    @Test(priority = 4)
    public void addNewCustomerTest() {
        // Navigate to Customers main menu
        WebElement customerMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='#']//p[contains(text(),'Customers')]")));
        customerMenu.click();

        // Wait for submenu to appear
        WebElement customerSubMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]")));

        // If still not displayed (due to slow animation), click main menu again
        if (!customerSubMenu.isDisplayed()) {
            customerMenu.click();
            wait.until(ExpectedConditions.visibilityOf(customerSubMenu));
        }

        // Click on Customers sub menu
        customerSubMenu.click();

        // Click Add New button
        WebElement addNewBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@class='btn btn-primary']")));
        addNewBtn.click();

        // Fill form
        driver.findElement(By.xpath("//input[@id='Email']")).sendKeys("sruthi2014@gmail.com");
        driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("1234");
        driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Jabir");
        driver.findElement(By.xpath("//input[@id='LastName']")).sendKeys("ep");
        driver.findElement(By.xpath("//label[@for='Gender_Male']")).click();
        driver.findElement(By.xpath("//input[@id='Company']")).sendKeys("Kran");
        driver.findElement(By.xpath("//input[@id='IsTaxExempt']")).click();

        // Select Newsletter
        WebElement newsletterDropdown = driver.findElement(
                By.xpath("//span[@class='select2-selection select2-selection--multiple']"));
        newsletterDropdown.click();

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@class='select2-search__field' and @role='searchbox']")));
        searchBox.sendKeys("nopCommerce admin demo store");

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class,'select2-results__option') and text()='nopCommerce admin demo store']")));
        option.click();

        // Select Vendor
        Select vendorSelect = new Select(driver.findElement(By.id("VendorId")));
        vendorSelect.selectByVisibleText("Vendor 1");

        // Checkbox
        WebElement mustChangePwd = driver.findElement(By.id("MustChangePassword"));
        if (!mustChangePwd.isSelected()) mustChangePwd.click();

        // Admin comment
        WebElement adminComment = driver.findElement(By.id("AdminComment"));
        adminComment.sendKeys("This is my admin comment.");

        // Save
        driver.findElement(By.name("save")).click();

        System.out.println("✅ New customer added successfully");
    }
    @Test(priority = 5)
    public void verifyLogoutTest() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click the Logout link
        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='/logout']")));
        logoutLink.click();

        // Wait until redirected to login page
        wait.until(ExpectedConditions.urlContains("/login"));

        // Verify the login page is displayed
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        if (loginButton.isDisplayed()) {
            System.out.println("✅ Logout successful, login page is displayed");
        } else {
            System.out.println("❌ Logout failed, login page not displayed");
        }
    }
    @Test(priority = 6)
    
    public void addNewCustomerAndSearchTest() {
    	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    	    // ---------------- LOGIN IF NOT LOGGED IN ----------------
    	    if (driver.getCurrentUrl().contains("/login")) {
    	        driver.findElement(By.id("Email")).clear();
    	        driver.findElement(By.id("Email")).sendKeys("admin@yourstore.com");
    	        driver.findElement(By.id("Password")).clear();
    	        driver.findElement(By.id("Password")).sendKeys("admin");
    	        driver.findElement(By.xpath("//button[@type='submit']")).click();
    	        wait.until(ExpectedConditions.titleContains("Dashboard"));
    	    }

    	// Navigate to Customers main menu
        WebElement customerMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@href='#']//p[contains(text(),'Customers')]")));
        customerMenu.click();

        // Wait for submenu to appear
        WebElement customerSubMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]")));

        // If still not displayed (due to slow animation), click main menu again
        if (!customerSubMenu.isDisplayed()) {
            customerMenu.click();
            wait.until(ExpectedConditions.visibilityOf(customerSubMenu));
        }

        // Click on Customers sub menu
        customerSubMenu.click();

       
        // ---------------- ADD NEW CUSTOMER ----------------
        WebElement addNewBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@class='btn btn-primary']")));
        addNewBtn.click();

        String newCustomerEmail = "seena@gmail.com"; // save email for search
        driver.findElement(By.id("Email")).sendKeys(newCustomerEmail);
        driver.findElement(By.id("Password")).sendKeys("1234");
        driver.findElement(By.id("FirstName")).sendKeys("liya");
        driver.findElement(By.id("LastName")).sendKeys("fathima");
        driver.findElement(By.xpath("//label[@for='Gender_Male']")).click();
        driver.findElement(By.id("Company")).sendKeys("Kran");
        driver.findElement(By.id("IsTaxExempt")).click();

        // Select Newsletter
        WebElement newsletterDropdown = driver.findElement(
                By.xpath("//span[@class='select2-selection select2-selection--multiple']"));
        newsletterDropdown.click();

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@class='select2-search__field' and @role='searchbox']")));
        searchBox.sendKeys("nopCommerce admin demo store");

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[contains(@class,'select2-results__option') and text()='nopCommerce admin demo store']")));
        option.click();

        // Select Vendor
        Select vendorSelect = new Select(driver.findElement(By.id("VendorId")));
        vendorSelect.selectByVisibleText("Vendor 1");

        // Checkbox & Admin comment
        WebElement mustChangePwd = driver.findElement(By.id("MustChangePassword"));
        if (!mustChangePwd.isSelected()) mustChangePwd.click();

        WebElement adminComment = driver.findElement(By.id("AdminComment"));
        adminComment.sendKeys("This is my admin comment.");

        // Save the customer
        driver.findElement(By.name("save")).click();
        System.out.println("✅ New customer added successfully");

        // ---------------- SEARCH NEW CUSTOMER ----------------
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-customers")));

        WebElement searchEmail = driver.findElement(By.id("SearchEmail"));
        searchEmail.clear();
        searchEmail.sendKeys(newCustomerEmail);

        WebElement searchButton = driver.findElement(By.id("search-customers"));
        searchButton.click();

        // Verify customer appears in grid
        WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("customers-grid")));
        if (table.getText().contains(newCustomerEmail)) {
            System.out.println("✅ New customer found in search results");
        } else {
            System.out.println("❌ New customer NOT found in search results");
        }
    }


    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

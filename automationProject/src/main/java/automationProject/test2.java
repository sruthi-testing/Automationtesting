package automationProject;

public class test2 {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		@Test
		public class Testng {
			
			public static WebDriver driver;
			
			@BeforeMethod
			public void setup() {
				
				WebDriverManager.chromedriver().setup();
				driver=new ChromeDriver();
				//wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			}
			//@Test
			
			/*public void login() throws InterruptedException {
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
				driver.manage().window().maximize();
				
				driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");//navigate to site
				
				WebElement username= driver.findElement(By.id("Email"));//locate username field
				
				WebElement password= driver.findElement(By.id("Password"));//locate password field
				
				WebElement loginButton= driver.findElement(By.xpath("//button[@type='submit']"));//locate login button
				username.clear();
				password.clear();
				
				username.sendKeys("admin@yourstore.com");
				
				password.sendKeys("admin");
				
				loginButton.click();
				
			/*	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
				
				WebElement customer= driver.findElement(By.xpath("//p[normalize-space()='Customers']"));
				
				wait.until(ExpectedConditions.elementToBeClickable(customer));
				
				customer.click();
				Thread.sleep(2000);

				WebElement customer1= driver.findElement(By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]"));
		        

		        customer1.click();
		        Thread.sleep(5000);
		        WebElement AddNew= driver.findElement(By.xpath("//a[@class='btn btn-primary']"));

		        AddNew.click();
		        
		        WebElement AddEmail= driver.findElement(By.xpath("//input[@id='Email']"));

		        AddEmail.click();
		        AddEmail.sendKeys("sruthi2014@gmail.com");
		     
		        WebElement Password= driver.findElement(By.xpath("//input[@id='Password']"));

		        Password.click();
		        Password.sendKeys("1234");
		       
		        WebElement firstName = driver.findElement(By.xpath("//input[@id='FirstName']"));
		        firstName.sendKeys("Jabir");

		        WebElement LastName= driver.findElement(By.xpath("//input[@id='LastName']"));

			      LastName.click();
			      LastName.sendKeys("ep");
			      WebElement Gender= driver.findElement(By.xpath("//label[@for='Gender_Male']"));
			
			      Gender.click();
			      WebElement CompanyName= driver.findElement(By.xpath("//input[@id='Company']"));

		      CompanyName.click();
		      CompanyName.sendKeys("Kran");
		    
		      WebElement Tax= driver.findElement(By.xpath("//input[@id='IsTaxExempt']"));

		      Tax.click();
		      //WebElement Newsletter= driver.findElement(By.xpath("input[@role='searchbox']"));

		      WebElement dropdown = driver.findElement(By.xpath("//span[@class='select2-selection select2-selection--multiple']"));
		      dropdown.click();

		      // 2. Wait for the search input to appear
		      WebDriverWait waitnew = new WebDriverWait(driver, Duration.ofSeconds(10));
		      WebElement searchBox = waitnew.until(ExpectedConditions.visibilityOfElementLocated(
		          By.xpath("//input[@class='select2-search__field' and @role='searchbox']")));

		      // 3. Type into the search box
		      searchBox.sendKeys("nopCommerce admin demo store");

		      // 4. Select the option from the results
		      WebElement option = waitnew.until(ExpectedConditions.elementToBeClickable(
		          By.xpath("//li[contains(@class,'select2-results__option') and text()='nopCommerce admin demo store']")));
		      option.click();
		   // Locate the dropdown using id
		   //  WebElement vendorDropdown = driver.findElement(By.id("VendorId"));

		      // Create a Select object
		     // Select select = new Select(vendorDropdown);

		      // 1️⃣ Select by visible text
		    // select.selectByVisibleText("Vendor 1");
		   // Locate first dropdown (using XPath with index)
		      WebElement vendorDropdown1 = driver.findElement(By.xpath("(//select[@id='VendorId'])[1]"));
		      Select select1 = new Select(vendorDropdown1);
		      select1.selectByVisibleText("Vendor 1");   // select by text
		      // OR select1.selectByValue("1");
		     

		   // Locate the checkbox
		      WebElement checkbox = driver.findElement(By.xpath("//input[@id='MustChangePassword']"));

		      // Check if it's already selected, if not then click
		      if (!checkbox.isSelected()) {
		          checkbox.click();}
		   // Locate the textarea
		      WebElement adminComment = driver.findElement(By.xpath("//textarea[@id='AdminComment']"));

		      // Click inside (optional, just to focus)
		      adminComment.click();

		      // Pass value into the textarea
		      adminComment.sendKeys("This is my admin comment.");
		      WebElement saveButton = driver.findElement(By.xpath("//button[@name='save']"));
		      saveButton.click();*/
		      
		      
		     /*WebElement salesBtn = driver.findElement(By.xpath("//p[contains(text(),'Sales')]"));
		      salesBtn.click();
		      WebElement ordersBtn = driver.findElement(By.xpath("//a[@href='/Admin/Order/List']//p[normalize-space()='Orders']"));
		      ordersBtn.click();
		      
		   // Locate dropdown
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
		    	} */
		      public void logintest2() throws InterruptedException {
		  		
		  		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  		
		  		driver.manage().window().maximize();
		  		
		  		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");//navigate to site
		  		
		  		WebElement username= driver.findElement(By.id("Email"));//locate username field
		  		
		  		WebElement password= driver.findElement(By.id("Password"));//locate password field
		  		
		  		WebElement loginButton= driver.findElement(By.xpath("//button[@type='submit']"));//locate login button
		  		username.clear();
		  		password.clear();
		  		
		  		username.sendKeys("admin@yourstore.com");
		  		
		  		password.sendKeys("admin");
		  		
		  		loginButton.click();
		  		
		  		String actualTitle = driver.getTitle();
		  		if (actualTitle.contains("Dashboard") && actualTitle.contains("nopCommerce administration")) {
		  		    System.out.println("✅ Page title looks correct: " + actualTitle);
		  		} else {
		  		    System.out.println("❌ Page title is incorrect: " + actualTitle);
		  		}
		  }
			
			
			
			@AfterMethod
			public void close() {
				//driver.close();
			}
			
			

		} 

	}
	

}

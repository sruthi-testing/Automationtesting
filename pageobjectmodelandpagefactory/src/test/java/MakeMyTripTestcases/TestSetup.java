package MakeMyTripTestcases;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import makemytripbase.BaseTest;

public class TestSetup extends BaseTest{
	@BeforeSuite
	public void setup() throws IOException {
		readPropertyFile();
		driverInitialization();
		
	}
	@AfterSuite
	public void tearDown() {
		driver.quit();
	}
	

}

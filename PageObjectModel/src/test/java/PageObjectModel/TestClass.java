package PageObjectModel;

import org.testng.annotations.Test;

public class TestClass extends BaseClass {
	
	@Test
    public void loginTest() {
        driver.get("https://practicetestautomation.com/practice-test-login/");

        PageFactory login = new PageFactory(driver);

        login.login("student", "Password123");
    }

}

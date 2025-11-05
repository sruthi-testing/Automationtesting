package automationProject;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.DataProvider;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;

import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class READEXCEL {

    WebDriver driver;

    // -------------------- Setup --------------------
    @BeforeClass
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    // -------------------- Read Excel Data --------------------
    public static Object[][] readExcelData(String filePath, String sheetName) {
        Object[][] data = null;

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            int rowCount = sheet.getPhysicalNumberOfRows();
            Row headerRow = sheet.getRow(0);

            int colCount = 0;
            for (Cell cell : headerRow) {
                if (cell != null && !cell.toString().trim().isEmpty()) {
                    colCount++;
                }
            }

            data = new Object[rowCount - 1][colCount];
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.getCell(j);
                    data[i - 1][j] = (cell != null) ? cell.toString().trim() : "";
                }
            }

            System.out.println("✅ Excel data loaded: " + Arrays.deepToString(data));

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }

    // -------------------- Data Provider --------------------
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = "C:\\Users\\<YourName>\\Downloads\\datasheet.xlsx";
        return readExcelData(filePath, "Sheet1");
    }

    // -------------------- Test --------------------
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        driver.get("https://admin-demo.nopcommerce.com/login");

        System.out.println("🔹 Trying login with: " + username + " | " + password);

        driver.findElement(By.id("Email")).clear();
        driver.findElement(By.id("Email")).sendKeys(username);

        driver.findElement(By.id("Password")).clear();
        driver.findElement(By.id("Password")).sendKeys(password);

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        String title = driver.getTitle();
        if (title.contains("Dashboard")) {
            System.out.println("✅ Login successful for: " + username);
        } else {
            System.out.println("❌ Login failed for: " + username);
        }
    }

    // -------------------- Cleanup --------------------
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}

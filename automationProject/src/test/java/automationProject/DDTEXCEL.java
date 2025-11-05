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
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DDTEXCEL {

    public static WebDriver driver;
    WebDriverWait wait;
    static int totalTests = 0;
    static int passedTests = 0;
    static int failedTests = 0;

    // -------------------- Setup --------------------
    @BeforeClass
    public void setup() {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    
    // -------------------- Read Excel Data --------------------
    public static Object[][] readExcelData(String filePath, String sheetName) {
        Object[][] data = null;

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook wb = WorkbookFactory.create(fis)) {

            Sheet sheet = wb.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("❌ Sheet not found: " + sheetName);
                return new Object[0][0];
            }

            int rowCount = sheet.getPhysicalNumberOfRows();
            if (rowCount <= 1) {
                System.out.println("⚠️ No data rows found in sheet: " + sheetName);
                return new Object[0][0];
            }

            // ✅ Dynamically count non-empty header columns only
            Row headerRow = sheet.getRow(0);
            int colCount = 0;
            for (Cell cell : headerRow) {
                if (cell != null && !cell.toString().trim().isEmpty()) {
                    colCount++;
                }
            }

            // Initialize data array
            data = new Object[rowCount - 1][colCount];

            // ✅ Read data row by row (skip header)
            for (int i = 1; i < rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue; // skip empty rows

                for (int j = 0; j < colCount; j++) {
                    Cell cell = row.ge5tCell(j);
                    String cellValue = (cell != null) ? cell.toString().trim() : "";
                    data[i - 1][j] = cellValue;
                }
            }

            System.out.println("✅ Excel data read successfully from: " + sheetName);
            System.out.println(Arrays.deepToString(data)); // Optional: debug print

        } catch (IOException e) {
            e.printStackTrace();
        }

        return data;
    }

    // -------------------- Data Provider --------------------
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String filePath = "C:\\Users\\Sruthi Sudhakaran\\Downloads\\datasheet.xlsx";
        String sheetName = "Sheet1"; // ✅ Ensure this matches your sheet name
        return readExcelData(filePath, sheetName);
    }

    // -------------------- Test --------------------
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        totalTests++;
        driver.get("https://galaxy.kran.co.in/");

        System.out.println("🔹 Trying login with: " + username + " | " + password);

        driver.findElement(By.id("un")).clear();
        driver.findElement(By.id("un")).sendKeys(username);

        driver.findElement(By.id("pw")).clear();
        driver.findElement(By.id("pw")).sendKeys(password);

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        // Validation logic
        try {
            String title = driver.getTitle();
            if (title.contains("Galaxy")) {
                passedTests++;
                System.out.println("✅ Login Passed for: " + username);
            } else {
                failedTests++;
                System.out.println("❌ Login Failed for: " + username);
            }
        } catch (Exception e) {
            failedTests++;
            System.out.println("❌ Exception during login for: " + username);
        }
    
    }

    // -------------------- Teardown --------------------
    @AfterClass
    public void tearDown() {
        driver.quit();
//        System.out.println("\n===============================================");
//        System.out.println("              TEST EXECUTION SUMMARY");
//        System.out.println("===============================================");
//        System.out.println("Total tests run: " + totalTests);
//        System.out.println("Passes: " + passedTests);
//        System.out.println("Failures: " + failedTests);
//        System.out.println("===============================================");
    }
}







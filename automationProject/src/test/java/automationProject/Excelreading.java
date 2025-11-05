package automationProject;
import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
import java.io.IOException;
public class Excelreading {


	 public static void main(String[] args) throws IOException {

	        // ✅ Path to your Excel file
	        String filePath = "C:\\Users\\Sruthi Sudhakaran\\Downloads\\pareshram 2.O edit services.xlsx";

	        // ✅ Open the Excel file
	        FileInputStream fis = new FileInputStream(filePath);

	        // ✅ Create a workbook instance for .xlsx file
	        Workbook workbook = WorkbookFactory.create(fis);

	        // ✅ Get the sheet by name
	        Sheet sheet = workbook.getSheet("Department edit");

	        if (sheet == null) {
	            System.out.println("❌ Sheet not found! Check sheet name.");
	            workbook.close();
	            return;
	        }

	        // ✅ Loop through rows and columns
	        for (Row row : sheet) {
	            for (Cell cell : row) {

	                // Convert cell value to string regardless of type
	                DataFormatter dataFormatter = new DataFormatter();
	                String cellValue = dataFormatter.formatCellValue(cell);

	                System.out.print(cellValue + "\t"); // print with tab space
	            }
	            System.out.println(); // move to next line
	        }

	        // ✅ Close resources
	        workbook.close();
	        fis.close();

	        System.out.println("\n✅ Excel data printed successfully!");
	    }
	}
		

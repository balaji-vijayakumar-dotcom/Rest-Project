package datadriventest;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Data_Library {

	public static Object[][] readdataexcel() throws IOException {

		XSSFWorkbook wbook = new XSSFWorkbook("./utilities/Data_Post.xlsx");
		XSSFSheet sheet = wbook.getSheet("Sheet1");
		int rowcount = sheet.getLastRowNum();
		int colcount = sheet.getRow(0).getLastCellNum();
		String data[][] = new String[rowcount][colcount];

		for (int i = 1; i <= rowcount; i++) {
			XSSFRow row = sheet.getRow(i);
			for (int j = 0; j < colcount; j++) {
				XSSFCell cell = row.getCell(j);
				data[i - 1][j] = cell.getStringCellValue();
//				String cellvalue = cell.getStringCellValue();
//				System.out.println("The Cell Value are:-" + cellvalue);
			}

		}

		wbook.close();
		return data;
	}

}

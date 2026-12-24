package palash.utilities;

import static palash.utilities.ConfigurationRead.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelUtility {

	public static final Workbook wb;

	static {
		try {
			File file = new File(receiveProperty("excelTestData"));
			try (FileInputStream stream = new FileInputStream(file)) {
				wb = new XSSFWorkbook(stream);
			}
		} catch (IOException e) {
			throw new RuntimeException("Failed to load the Excel file", e);
		}
	}

	public static Object[][] getTestData() {
		Sheet sheet = wb.getSheet("Login");
		if (sheet == null) {
			throw new RuntimeException("Sheet 'Login' was not found in the Excel file");
		}

		List<Object[]> dataList = new ArrayList<>();
		DataFormatter formatter = new DataFormatter();

		// Row 0 is the header; start from row 1.
		for (int r = 0; r <= sheet.getLastRowNum(); r++) {
			Row row = sheet.getRow(r);
			if (row == null) {
				continue;
			}

			List<Object> values = new ArrayList<>();
			for (int c = 0; c < row.getLastCellNum(); c++) {
				org.apache.poi.ss.usermodel.Cell cell = row.getCell(c);
				if (cell == null) {
					continue;
				}

				String value = formatter.formatCellValue(cell).trim();
				if (!value.isEmpty()) {
					values.add(value);
				}
			}

			if (!values.isEmpty()) {
				dataList.add(values.toArray());
			}
		}

		return dataList.toArray(new Object[dataList.size()][]);
	}

	@DataProvider(name = "Data")
	public static Object[][] giveValues() throws IOException {
		return getTestData();
	}
}
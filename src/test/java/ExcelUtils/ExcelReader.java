package ExcelUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import GenricData.ConstantGenricData;

public class ExcelReader {


		public static List<Map<String, String>> extractQueryParamsFromExcel(String filePath) {
			List<Map<String, String>> allQueryParams = new ArrayList<>();

			try (FileInputStream file = new FileInputStream(new String(filePath));
					Workbook workbook = new XSSFWorkbook(file)) {

				Sheet sheet = workbook.getSheetAt(0);
				Row headerRow = sheet.getRow(0);

				for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
					Row currentRow = sheet.getRow(rowIndex);
					if (currentRow == null)
						continue;

					Map<String, String> queryParams = new HashMap<>();

					for (int cellIndex = 0; cellIndex < headerRow.getLastCellNum(); cellIndex++) {
						Cell headerCell = headerRow.getCell(cellIndex);
						Cell valueCell = currentRow.getCell(cellIndex);

						if (headerCell == null || valueCell == null)
							continue;

						headerCell.setCellType(CellType.STRING);
						valueCell.setCellType(CellType.STRING);

//						String key = headerCell.getStringCellValue().replaceAll("^\"|\"$", "").trim();
//						String value = valueCell.getStringCellValue().replaceAll("^\"|\"$", "").trim();
						
						String key = headerCell.getStringCellValue().replace("\"", "").trim();
						String value = valueCell.getStringCellValue().replace("\"", "").trim();

						// ✅ Add to queryParams map
	                    queryParams.put(key, value);
						
					}

					if (!queryParams.isEmpty()) {
						allQueryParams.add(queryParams);
					}
				}

			} catch (IOException e) {
				e.printStackTrace();
			}

			return allQueryParams;
		}

	}




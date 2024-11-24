package utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

    public static List<Object[]> readExcel(String filePath) {
        List<Object[]> testData = new ArrayList<>();
        try {
            FileInputStream fis = new FileInputStream(new File(filePath));
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheetAt(0); 
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue;
                
                String testCaseId = row.getCell(0).getStringCellValue();
                String operation = row.getCell(1).getStringCellValue();
                String endpoint = row.getCell(2).getStringCellValue();
                String inputData = row.getCell(3).getStringCellValue();
                int expectedStatusCode = (int) row.getCell(4).getNumericCellValue();
                
                testData.add(new Object[]{testCaseId, operation, endpoint, inputData, expectedStatusCode});
            }
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return testData;
    }
}

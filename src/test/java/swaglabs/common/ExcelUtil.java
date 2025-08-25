package swaglabs.common;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelUtil {

    public static List<String[]> readExcel(String filePath) throws IOException {
        List<String[]> dataList = new ArrayList<>();
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        Iterator<Row> rowIterator = sheet.iterator();
        rowIterator.next(); // Skip header row

        while (rowIterator.hasNext()) {
            Row row = rowIterator.next();
            String scenario = row.getCell(0).getStringCellValue();
            String username = (row.getCell(1) != null) ? row.getCell(1).getStringCellValue() : "";
            String password = (row.getCell(2) != null) ? row.getCell(2).getStringCellValue() : "";

            dataList.add(new String[]{scenario, username, password});
        }

        workbook.close();
        fis.close();
        return dataList;
    }
}

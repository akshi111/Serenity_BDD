package utils;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutils {
    private Sheet sheet;

    public Excelutils(String filePath, String sheetName) {
        try {
            FileInputStream file = new FileInputStream(filePath);
            Workbook wb = new XSSFWorkbook(file);
            sheet = wb.getSheet(sheetName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    public String getCelldata(int row, int col) {
        if (sheet.getRow(row) == null) {
            return "";
        }
        Cell cell = sheet.getRow(row).getCell(col);
        if (cell == null) {
            return "";
        }
        if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((int) cell.getNumericCellValue());
        } else {
            return cell.getStringCellValue();
        }
    }

}

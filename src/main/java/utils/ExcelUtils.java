package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Utility class for Excel operations
 */
public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;
    private FileInputStream fileInputStream;
    private FileOutputStream fileOutputStream;

    public ExcelUtils(String filePath) {
        try {
            fileInputStream = new FileInputStream(new File(filePath));
            workbook = new XSSFWorkbook(fileInputStream);
        } catch (IOException e) {
            throw new RuntimeException("Error reading Excel file: " + e.getMessage());
        }
    }

    public void setSheet(String sheetName) {
        sheet = workbook.getSheet(sheetName);
    }

    public void setSheet(int sheetIndex) {
        sheet = workbook.getSheetAt(sheetIndex);
    }

    public String getCellValue(int rowNumber, int cellNumber) {
        try {
            Row row = sheet.getRow(rowNumber);
            Cell cell = row.getCell(cellNumber);
            return cell.getStringCellValue();
        } catch (Exception e) {
            return "";
        }
    }

    public void setCellValue(int rowNumber, int cellNumber, String value) {
        Row row = sheet.getRow(rowNumber);
        if (row == null) {
            row = sheet.createRow(rowNumber);
        }
        Cell cell = row.createCell(cellNumber);
        cell.setCellValue(value);
    }

    public int getRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    public int getColumnCount(int rowNumber) {
        Row row = sheet.getRow(rowNumber);
        return row != null ? row.getPhysicalNumberOfCells() : 0;
    }

    public void saveExcel(String filePath) {
        try {
            fileOutputStream = new FileOutputStream(new File(filePath));
            workbook.write(fileOutputStream);
            fileOutputStream.close();
        } catch (IOException e) {
            throw new RuntimeException("Error saving Excel file: " + e.getMessage());
        }
    }

    public void close() {
        try {
            if (workbook != null) workbook.close();
            if (fileInputStream != null) fileInputStream.close();
        } catch (IOException e) {
            throw new RuntimeException("Error closing Excel file: " + e.getMessage());
        }
    }
}


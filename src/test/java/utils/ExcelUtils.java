package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {

    private static final String FILE_PATH = System.getProperty("user.dir")
            + File.separator + "src" + File.separator + "test"
            + File.separator + "resources" + File.separator + "TestData.xlsx";

    static {
        File file = new File(FILE_PATH);
        if (!file.exists() || file.length() == 0) {
            createTestDataFile();
        }
    }

    private static void createTestDataFile() {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("LoginData");
            String[][] data = {
                    {"username", "password"},
                    {"standard_user", "secret_sauce"},
                    {"problem_user", "secret_sauce"},
                    {"performance_glitch_user", "secret_sauce"},
                    {"error_user","secret_sauce"},
                    {"visual_user", "secret_sauce"}
            };
            for (int i = 0; i < data.length; i++) {
                Row row = sheet.createRow(i);
                for (int j = 0; j < data[i].length; j++) {
                    row.createCell(j).setCellValue(data[i][j]);
                }
            }
            try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
                workbook.write(fos);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to create TestData.xlsx", e);
        }
    }

    public static List<String[]> getLoginData() {
        List<String[]> data = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(FILE_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheet("LoginData");
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                String username = row.getCell(0).getStringCellValue();
                String password = row.getCell(1).getStringCellValue();
                data.add(new String[]{username, password});
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read TestData.xlsx", e);
        }
        return data;
    }
}

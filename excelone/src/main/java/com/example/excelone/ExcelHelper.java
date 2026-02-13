package com.example.excelone;


import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;
public class ExcelHelper {

    public static List<Employee> excelToEmployees(MultipartFile file) {
        List<Employee> list = new ArrayList<>();

        try {
            InputStream is = file.getInputStream();
            Workbook workbook = new XSSFWorkbook(is);
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header

                Employee emp = new Employee();
                emp.setName(row.getCell(0).getStringCellValue());
                emp.setEmail(row.getCell(1).getStringCellValue());
                emp.setSalary(row.getCell(2).getNumericCellValue());

                list.add(emp);
            }

            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}


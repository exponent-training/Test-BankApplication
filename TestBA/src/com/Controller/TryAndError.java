package com.Controller;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class TryAndError {

	public static void main(String[] args) {

		try (XSSFWorkbook workbook = new XSSFWorkbook()) {
			XSSFSheet sheet = workbook.createSheet("Users");
			Row header = sheet.createRow(0);
			header.createCell(0).setCellValue("Username");
			header.createCell(1).setCellValue("Password");
			header.createCell(2).setCellValue("Role");
			header.createCell(3).setCellValue("Balance");

			try (FileOutputStream out = new FileOutputStream("F:\\jars\\users.xlsx")) {
				workbook.write(out);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

package com.DAO;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.Entity.User;

public class UserExcelDaoImpl implements UserDAO {
	private static final String FILE_NAME = "users.xlsx";
	private static Map<String, User> users = new HashMap<>();

	public UserExcelDaoImpl() {
		File file = new File("F:\\jars\\" + FILE_NAME);
		if (!file.exists()) {
			createExcelFile();
		}
	}

	private void createExcelFile() {
		try (XSSFWorkbook workbook = new XSSFWorkbook()) {
			XSSFSheet sheet = workbook.createSheet("Users");
			Row header = sheet.createRow(0);
			header.createCell(0).setCellValue("Username");
			header.createCell(1).setCellValue("Password");
			header.createCell(2).setCellValue("Role");
			header.createCell(3).setCellValue("Balance");

			try (FileOutputStream out = new FileOutputStream("F:\\jars\\" + FILE_NAME)) {
				workbook.write(out);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public User getUser(String username) {

//		return users.get(username);

		User user = null;

		try (FileInputStream fis = new FileInputStream("F:\\jars\\" + FILE_NAME);
				XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheetAt(0);
			for (Row row : sheet) {
				if (row.getRowNum() == 0)
					continue; // skip header

				Cell userCell = row.getCell(0);
				if (userCell.getStringCellValue().equals(username)) {
					String name = row.getCell(0).getStringCellValue();
					String password = row.getCell(1).getStringCellValue();
					String role = row.getCell(2).getStringCellValue();

//					double balance = row.getCell(3).getNumericCellValue();

					System.out.println(role);
					User user1 = new User();
					user1.setUsername(username);
					user1.setRole(role);
					user1.setPassword(password);

					user = user1;
					break;

				}
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

		System.out.println(user);

		return user;

	}

	@Override
	public boolean userAlreadyExist(String username) {

		/*
		 * User user = users.get(username); System.out.println(user); if (user != null)
		 * {
		 * 
		 * return true;
		 * 
		 * }
		 * 
		 * return false;
		 */

		return getUser(username) != null;

	}

	@Override
	public void addUser(User user) {

		/*
		 * if (user != null) { users.put(user.getUsername(), user); }
		 */

		try (FileInputStream fis = new FileInputStream("F:\\jars\\" + FILE_NAME);
				XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

			Sheet sheet = workbook.getSheetAt(0);
			int lastRowNum = sheet.getLastRowNum() + 1;

			Row row = sheet.createRow(lastRowNum);
			row.createCell(0).setCellValue(user.getUsername());
			row.createCell(1).setCellValue(user.getPassword());
			row.createCell(2).setCellValue(user.getRole());

			try (FileOutputStream out = new FileOutputStream("F:\\jars\\" + FILE_NAME)) {
				workbook.write(out);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}

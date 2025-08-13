package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Myconnection {

	// 1. class constructor -> private

	private Myconnection() {
	}

//	2. static variable (instance) -> Connection.

//	 1 st time -> con==object
	private static Connection con = null;

	// 3. static method -> generateConnection();

	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		if (con == null) {
			Class.forName("com.mysql.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/TestBankApplication", "root", "root");
		}

		return con;
	}
}

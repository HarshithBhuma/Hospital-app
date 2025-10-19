package com.ex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

	public static Connection getDatabaseConn() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		String url = "jdbc:mysql://localhost:3306/hospital";
		String username = "root";
		String password = "root";

		Connection conn = DriverManager.getConnection(url, username, password);
		return conn;

	}

}

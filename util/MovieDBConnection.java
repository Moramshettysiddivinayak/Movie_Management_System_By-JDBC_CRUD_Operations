package com.codegnan.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MovieDBConnection {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/moviedb";
	static final String userName = "root";
	static final String password = "root";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(jdbc_url,userName,password);
	}
}

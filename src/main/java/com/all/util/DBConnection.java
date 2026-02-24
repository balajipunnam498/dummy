package com.all.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static Connection con=null;
	public static Connection getConnection() {
		
		if(con==null) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		  con = DriverManager.getConnection(Constants.URL,Constants.USERNAME,Constants.PASSWORD);
		  
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
		return con;
	}
}

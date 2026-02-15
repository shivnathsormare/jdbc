package com.user.util;
import java.sql.Connection;
import java.sql.DriverManager;

public class Util {
	
	 private static String url="jdbc:mysql://localhost:3306/shivnath";
	private static String username="root";
	private  static String password="root";
	
	public static  Connection createConnection() {
		
		Connection con=null;
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection(url,username,password);
		
	}catch(Exception a) {
		a.getStackTrace();
		
		
	}
		
		return con;
	
	}
}

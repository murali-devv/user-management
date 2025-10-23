package com.murali.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	static Connection con;
	public static Connection getConnection() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/b47","root","Murali@028");
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return con;
		
	}
}

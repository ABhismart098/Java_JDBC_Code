package JDBC;

import java.sql.Connection;

import java.sql.DriverManager;

public class Jdbc_connection {
	public static final String localDeriverString = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/advancejava";
	public static final String User = "root";
	public static final String PASS_STRING = "1234";
	
	
	public static void main(String[] args) {
		
		try {
			Class.forName(localDeriverString);
			
			Connection con = DriverManager.getConnection(URL,User,PASS_STRING);
			
			if(con != null) {
				System.out.println("Connection has been Establish ");
			}
			else {
				System.out.println("opps Try Again");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
		
	}
	

}

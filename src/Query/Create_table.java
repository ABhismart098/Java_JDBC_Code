package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Create_table {
	public static final String localDeriverString = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/advancejava";
	public static final String User = "root";
	public static final String PASS_STRING = "1234";
	public static final String Create_table = "create table students(id int, name varchar(50), age int)";
	public static void main(String[] args) {
		
		
		try {
			Class.forName(localDeriverString);
			Connection con = DriverManager.getConnection(URL,User,PASS_STRING);
			if(con != null) {
				System.out.println("Conncted");
			}else {
				System.out.println("Failled");
			}
			
			Statement stm =con.createStatement();
			stm.executeUpdate(Create_table);
			System.out.println("table created");
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}

}

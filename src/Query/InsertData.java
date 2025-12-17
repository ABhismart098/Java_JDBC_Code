package Query;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData {
	public static final String localDeriverString = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/advancejava";
	public static final String User = "root";
	public static final String PASS_STRING = "1234";
	public static final String insetdata = "INSERT INTO students (id, name, age) VALUES (2, 'Ajay', 25)";;
	public static void main(String[] args) {
		
		try {
			
			Class.forName(localDeriverString);
			
			Connection conn = DriverManager.getConnection(URL,User,PASS_STRING);
			Statement stm  = conn.createStatement();
		int k =	stm.executeUpdate(insetdata);
		if(k>0) {
			System.out.println("Print data  " + insetdata);
		}else {
			System.out.println("Sorry not be send a data ");
		}
			
			
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	

}

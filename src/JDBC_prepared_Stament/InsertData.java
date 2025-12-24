package JDBC_prepared_Stament;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.PseudoColumnUsage;
import java.sql.Statement;

public class InsertData {
	public static final String localDeriverString = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/advancejava";
	public static final String User = "root";
	public static final String PASS_STRING = "1234";
	public static final String insetdata = "INSERT INTO students (id, name, age) VALUES (?,?,?)";
	public static void main(String[] args) {
		
		try {
			
			Class.forName(localDeriverString);
			
			Connection conn = DriverManager.getConnection(URL,User,PASS_STRING);
			Statement stm  = conn.createStatement();
			PreparedStatement p = conn.prepareStatement(insetdata);  
			
			//Change input data into a java code to normal text
			InputStreamReader is = new InputStreamReader(System.in);
			BufferedReader br= new BufferedReader(is);
			
			
			// User provide value 
			
			System.out.println("Enter Your ID");
			int id = Integer.parseInt(br.readLine());
			
			
			System.out.println("Enter Your Name");
			String name = (br.readLine());
			
			
			System.out.println("Enter Your Age");
			int age = Integer.parseInt(br.readLine());
			
			p.setInt(1, id);
			
			p.setString(2, name);
			
			p.setInt(3, age);
			
			int k = p.executeUpdate();
			
			if(k>0) {
				System.out.println("Record has been Insert");
			}else {
				System.out.println("Query Execution Failed");
			}
			
			
			
			
			
			
		
			
			
			
			
			
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	

}

package MavenDemo;

import java.sql.*;
import java.util.Scanner;
  
   public class Main {





    private static final String url = "jdbc:mysql://localhost:3306/CompanyDB";
    private static final String username = "root";
    private static final String password = "Arsalan@786";
    
    public static void main(String[] args) {
    	
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
    	
    	try {
			Connection c = DriverManager.getConnection(url , username , password);
		
			
			String query = "SELECT * FROM Students WHERE id = ?";
			
			
			PreparedStatement PS = c.prepareStatement(query);
			
			
			
			PS.setInt(1, 1);
			
		ResultSet RS = PS.executeQuery();
		
		if(RS.next()) {
			int id = RS.getInt("id");
			String Name = RS.getString("name");
			int Age = RS.getInt("age");
			int Marks = RS.getInt("Marks");
			
			System.out.println("Id : " + id);
			System.out.println("Name : " + Name);
			System.out.println("Age : " + Age);
			System.out.println("Marks : " + Marks);


		}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		/*	int RowsAffected = PS.executeUpdate();
			
			if(RowsAffected > 0 ) {
				System.out.println("Data Inserted SucccessFully");
			}  else {
				System.out.println("Data Not Inserted");
			}
    	
    	
    	*/

    	} catch (SQLException e) {
			
			e.printStackTrace();
		}
  
	}

}

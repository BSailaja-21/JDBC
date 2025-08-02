package com.nec;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Example {

	public static void main(String[] args) throws SQLException 
	{
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("loaded sucessfully");
		
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/csec","root","123456");
		Statement stmt = con.createStatement();
		System.out.println("connection created");
		//String createtable ="create table user(id int,name varchar(20))";
		//stmt.executeUpdate(createtable);
		
		//String insertData="INSERT INTO USER(id, name) values(1,'ssss')";
		//stmt.executeUpdate(insertData);
		//System.out.println("data inserted succesfully"); //we are not using url thats why we use execute update
		
		
		//select
		//ResultSet rs=stmt.executeQuery("select * from user");
		//System.out.println("data retrieved successfully");
		//while(rs.next()) {
			//System.out.println("ID"+rs.getInt("id")+"Name"+rs.getString("name"));
		//}
		
		//update
		
		//String updateData="update user set name='Sailaja' where id=1";
		//stmt.executeUpdate(updateData);
		//System.out.println("update data successfully");
		
		//delete
		
		String deleteData="delete from user where id =2";

		
		stmt.executeUpdate(deleteData);
		System.out.println("data2 deleted successfully");
		con.close();
		}catch(ClassNotFoundException e) {
			System.out.println("failed");
			e.printStackTrace();
			
		}
		
	}
	

}

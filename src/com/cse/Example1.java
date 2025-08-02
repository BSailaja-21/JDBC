package com.cse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class Example1 {

	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/csec","root","123456");
			//PreparedStatement ps=con.prepareStatement("insert into user (id,name) values(?,?)");
			//ps.setInt(1, 101);
			//ps.setString(2, "abc");
			//ps.executeUpdate();
			//System.out.println("data inserted successfully");
			
			//update
			
			//String UpdateQuery = "update user set name=? where id=?";
			//PreparedStatement ups=con.prepareStatement(UpdateQuery);
			//ups.setString(1, "Hema");
			//ups.setInt(2, 1);
			//ups.executeUpdate();
			//System.out.println("updated successfully");
			
			//delete
			
			//String deleteData="delete from user where id=?";
			//PreparedStatement dps=con.prepareStatement(deleteData);
			//dps.setInt(1, 1);
			//dps.executeUpdate();
			//System.out.println("delete data successfully");
			
			
			//dps.close();
			
			
			
			
			//ups.close();
			//ps.close();
			con.close();
			
		

	}

}

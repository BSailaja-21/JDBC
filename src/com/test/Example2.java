package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.CallableStatement;

public class Example2 {

	public static void main(String[] args) throws SQLException, ClassNotFoundException{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/csec","root","123456");
		CallableStatement stmt=(CallableStatement) con.prepareCall("{CALL TransferAmount(1,2,100.00)}");
		System.out.println("amount transfered");
		stmt.execute();
		stmt.close();
		con.close();
		
		

	}

}

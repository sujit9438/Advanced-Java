package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JdbcApp2 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uname="sujit";
	static String pwd="Sujit123";
	
	static Connection getCon()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			 con=DriverManager.getConnection(DBurl, uname, pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	void connect() 
	{
		try 
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, uname, pwd);
			Statement stm =con.createStatement();
			ResultSet rs=stm.executeQuery("SELECT * FROM EMPLOYEE");
			while(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	
	public static void main(String[] args) throws ClassNotFoundException {
		JdbcApp2 obj= new JdbcApp2();
		obj.connect();
	}
}
package AdvancedLabTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Scanner;

public class TaskClob 
{
	Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String dbUrl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String dbPwd="Sujit123";
	
	public Connection getCon()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(dbUrl, uName, dbPwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	void task1()
	{
		
	}
}

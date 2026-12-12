package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class jdbcApp16 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String dbUrl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String dbPwd="Sujit123";
	
	Scanner sc=new Scanner(System.in);
	
	static String sqlQuery1="insert into emp11 values(?,?)";
	
	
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
	void meth1()
	{
		System.out.println("Implementing Batch Processing on statement");
		try
		{
			Connection con=getCon();
			Statement stmt=con.createStatement();
			
			System.out.println("How many queries you want to add to the batch");
			int number=Integer.parseInt(sc.nextLine());
			for(int i=1;i<=number;i++)
			{
				System.out.println("Enter "+i+" Query");
				stmt.addBatch(sc.nextLine());
			}
			System.out.println("all "+number+"  added to the batch");
			int [] arr=stmt.executeBatch();
			for(int e:arr)
			{
				System.out.println("*******"+e+"********");
				stmt.clearBatch();
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void meth2()
	{
		System.out.println("Implementing Batch Processing on Prepared statement");
		try
		{
			Connection con=getCon();
			
			PreparedStatement pstmt=con.prepareStatement(sqlQuery1);
			
			System.out.println("How many data you want to insert in emp11");
			int number=Integer.parseInt(sc.nextLine());
			
			for(int i=1;i<=number;i++)
			{
				System.out.println("Enter eid");
				String eid=sc.nextLine();
				System.out.println("enter name");
				String name=sc.nextLine();
				
				pstmt.setString(1, eid);
				pstmt.setString(2, name);
				
				pstmt.addBatch();
			}
			int [] arr=pstmt.executeBatch();
			for(int e:arr)
			{
				System.out.println("*******"+e+"********");
				pstmt.clearBatch();
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		jdbcApp16 obj=new jdbcApp16();
		obj.meth2();
	}
}

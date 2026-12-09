package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class jdbcApp9 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	Scanner sc = new Scanner(System.in);
	
	void meth1()
	{
		System.out.println("Implementing callable statement");
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, uName, pwd);
			CallableStatement cstmt=con.prepareCall("{call insertEmpData(?,?,?,?,?)}");
			
			System.out.println("employee eid");
			String eid=sc.nextLine();
			System.out.println("employee ename");
			String ename=sc.nextLine();
			System.out.println("employee edesg");
			String edesg=sc.nextLine();
			System.out.println("employee ebsal");
			int ebasal=Integer.parseInt(sc.nextLine());
			
			float etsal=(float)(ebasal+(ebasal*0.35)+(ebasal*0.10));
			
			cstmt.setString(1, eid);
			cstmt.setString(2, ename);
			cstmt.setString(3, edesg);
			cstmt.setInt(4, ebasal);
			cstmt.setFloat(5, etsal);
			
			boolean flag=cstmt.execute();
			
			if(flag)
			{
				System.out.println("data not inserted");
			}
			else
			{
				System.out.println("Data inserted");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void meth2()
	{
		System.out.println("Retrive data by using callable");
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, uName, pwd);
			
			CallableStatement cstmt=con.prepareCall("{call retriveEmpData(?,?,?,?,?)}");
			
			System.out.println("Enter emp ID");
			String eid=sc.nextLine();
			
			cstmt.setString(1, eid);
			
			cstmt.registerOutParameter(2,Types.VARCHAR);
			cstmt.registerOutParameter(3,Types.VARCHAR);
			cstmt.registerOutParameter(4,Types.INTEGER);
			cstmt.registerOutParameter(5,Types.FLOAT);
			
			cstmt.execute();
			
			System.out.println("Emp id "+eid);
			System.out.println("emp name "+cstmt.getString(2));
			System.out.println("emp desg "+cstmt.getString(3));
			System.out.println("emp bsal "+cstmt.getInt(4));
			System.out.println("emp tsal "+cstmt.getFloat(5));
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void meth3()
	{
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, uName, pwd);
			
			CallableStatement cstmt=con.prepareCall("{call ?:=retriveTsal(?)}");
			
			System.out.println("Enter emp ID");
			String eid=sc.nextLine();
			
			cstmt.setString(2, eid);
			cstmt.registerOutParameter(1, Types.FLOAT);
			
			cstmt.execute();
			
			System.out.println("Emp id is :-"+eid+" total salary is "+cstmt.getString(1));
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		new jdbcApp9().meth3();
	}
}

package AdvancedLabTask;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Task1Blob 
{
	
	Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String dbUrl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String dbPwd="Sujit123";
	
	static String sqlQuery1="insert into employeedata values(?,?,?)";
	static String sqlQuery2="select PROFILEPHOTO from employeedata where EMPLOYEEID=?";
	
	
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
		try
		{
			Connection con=getCon();
			PreparedStatement pstmt=con.prepareStatement(sqlQuery1);
			
			System.out.println("Enter employee id");
			int id=Integer.parseInt(sc.nextLine());
			
			System.out.println("Enter employee name");
			String name=sc.nextLine();
			
			FileInputStream fis=new FileInputStream("/Users/sujit/Downloads/Core_Java_Syllabus.pdf.zip");
			
			pstmt.setInt(1, id);
			pstmt.setString(2, name);
			pstmt.setBlob(3, fis);
			
			int rowCount=pstmt.executeUpdate();
			
			if(rowCount==0)
			{
				throw new RuntimeException("Insertions Failed");
			}
			else
			{
				System.out.println("Sucessfully Insert");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	void task2()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstmt2=con.prepareStatement(sqlQuery2);
			
			System.out.println("Enter employee id for data retriving");
			int eid=Integer.parseInt(sc.nextLine());
			
			pstmt2.setInt(1, eid);
			
			ResultSet rs=pstmt2.executeQuery();
			
			if(rs.next())
			{
				Blob b=rs.getBlob(1);
				byte [] arr=b.getBytes(1,(int)b.length() );
				FileOutputStream fos=new FileOutputStream("/Users/sujit/Downloads/Core_Java_Syllabus1.pdf.zip");
				fos.write(arr);
				fos.close();
				System.out.println("Data retrive successfully");
			}
			else
			{
				throw new RuntimeException("data not retrived");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		Task1Blob obj= new Task1Blob();
		obj.task2();
	}
}

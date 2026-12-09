package AdvancedLabTask;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentAndCourseCallable 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	Scanner sc = new Scanner(System.in);
	
	void meth1()
	{
		System.out.println("Using Callable Statement");
		
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl , uName, pwd);
			 CallableStatement cstmt=con.prepareCall("{call RegisterStudent(?,?,?,?,?,?)}");
			
			System.out.println("Enter Student ID");
			int sid=Integer.parseInt(sc.nextLine());
			System.out.println("Enter Student Name");
			String sName= sc.nextLine();
			System.out.println("Enter Student email");
			String sEmail=sc.nextLine();
			
			System.out.println("Enter Course ID");
			int cId=Integer.parseInt(sc.nextLine());
			System.out.println("Enter Course Name");
			String cName=sc.nextLine();
			System.out.println("Enter Course FEE");
			double cFee=Double.parseDouble(sc.nextLine());
			
			
			cstmt.setInt(1, sid);
			cstmt.setString(2, sName);
			cstmt.setString(3, sEmail);
			cstmt.setInt(4, cId);
			cstmt.setString(5, cName);
			cstmt.setDouble(6, cFee);
			
			boolean flag=cstmt.execute();
			if(flag)
			{
				System.out.println("Student and course details not inserted");
			}
			else
			{
				System.out.println("Student and course details inserted successfully");
			}
			
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		new StudentAndCourseCallable().meth1();
	}
}

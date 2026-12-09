package AdvancedLabTask;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class RetriveStudentAndCourseDetailsByCallableStatement 
{
	Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	void meth1()
	{
		System.out.println("Retrive data from student and course by using callable statement");
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(DBurl, uName, pwd);
			CallableStatement cstmt =con.prepareCall("{call GetStudentCourseDetails(?,?,?,?,?,?)}");
			
			System.out.println("Enter Student id");
			int sid=Integer.parseInt(sc.nextLine());
			
			cstmt.setInt(1, sid);
			
			cstmt.registerOutParameter(2, Types.VARCHAR);
			cstmt.registerOutParameter(3, Types.VARCHAR);
			cstmt.registerOutParameter(4, Types.INTEGER);
			cstmt.registerOutParameter(5, Types.VARCHAR);
			cstmt.registerOutParameter(6, Types.DOUBLE);
			
			cstmt.execute();
			
			System.out.println("Student ID :- "+sid);
			System.out.println("Student Name :- "+cstmt.getString(2));
			System.out.println("Student email :- "+cstmt.getString(3));
			System.out.println("Student  course id:- "+cstmt.getInt(4));
			System.out.println("Student course name  :- "+cstmt.getString(5));
			System.out.println("Student course fee :- "+cstmt.getDouble(6));
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		new RetriveStudentAndCourseDetailsByCallableStatement().meth1();
	}
}

package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class jdbcApp5 
{
	static Scanner sc = new Scanner(System.in);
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
	public void patientOperation()
	{
		
		try
		{
			Connection con=jdbcApp5.getCon();
			PreparedStatement pstmt1=con.prepareStatement("INSERT INTO PATIENT VALUES(?,?,?,?)");
			PreparedStatement pstmt2=con.prepareStatement("SELECT * FROM PATIENT");
			PreparedStatement pstmt3=con.prepareStatement("SELECT * FROM PATIENT WHERE PID =?");
			PreparedStatement pstmt4=con.prepareStatement("UPDATE PATIENT SET AGE=? WHERE PID=?");
			PreparedStatement pstmt5=con.prepareStatement("DELETE FROM PATIENT WHERE PID=?");
			
			while(true)
			{
				System.out.println("welcome to patient database");
				System.out.println("1) Add patient data \n2) view patient data \n3)Retrive patient data \n4)update patient data \n5)delete patient data \n6) EXIT ");
				int choice=Integer.parseInt(sc.nextLine());
				switch(choice)
				{
				case 1:
					
					System.out.println("Adding Patient data");
					System.out.println("ENter patient id");
					String pid1=sc.nextLine();
					System.out.println("Enter Patient Name");
					String pname=sc.nextLine();
					System.out.println("Enter Patient Age");
					int page=Integer.parseInt(sc.nextLine());
					System.out.println("Enter Patient Contact");
					long contact=Long.parseLong(sc.nextLine());
					
					pstmt1.setString(1, pid1);
					pstmt1.setString(2, pname);
					pstmt1.setInt(3, page);
					pstmt1.setLong(4,contact);
					
					int rowCount=pstmt1.executeUpdate();
					if(rowCount==1)
					{
						System.out.println(pid1+" Recored inserted");
					}
					else
					{
						System.out.println("Recored insertion Failed");
						break;
					}
				case 2:
					
					System.out.println("View Patient data");
					ResultSet rs1=pstmt2.executeQuery();
					while(rs1.next())
					{
						System.out.println(rs1.getString(1)+"  "+rs1.getString(2)+"  "+rs1.getInt(3)+"  "+rs1.getLong(4));
					}
					break;
				case 3:
					
					System.out.println("Retrive patient data");
					System.out.println("Enter your paitent id");
					String pid=sc.nextLine();
					pstmt3.setString(1, pid);
					
					ResultSet rs2= pstmt3.executeQuery();
					if(rs2.next()) 
					{
						System.out.println(rs2.getString(1)+"  "+rs2.getString(2)+"  "+rs2.getInt(3)+"  "+rs2.getLong(4));
					}
					else
					{
						System.out.println("Paitent id does not exits ");
					}
				case 4:
					
					System.out.println("Update patient data");
					System.out.println("Enter patient id");
					String pid2=sc.nextLine();
					System.out.println("Enter age you want to update");
					int age=Integer.parseInt(sc.nextLine());
					pstmt4.setInt(1, age);
					pstmt4.setString(2, pid2);
					
					int rowCount2=pstmt4.executeUpdate();
					if(rowCount2==1)
					{
						System.out.println(pid2+" Recored updated");
					}
					else
					{
						System.out.println("Recored upadted Failed");
						break;
					}
				case 5:
					
					System.out.println("Delete data from databse");
					System.out.println("Enter patient id ");
					String pid3=sc.nextLine();
					pstmt5.setString(1, pid3);
					
					int rowCount3=pstmt5.executeUpdate();
					if(rowCount3==1)
					{
						System.out.println(pid3+" Recored deleted");
					}
					else
					{
						System.out.println("Recored deletion Failed");
						break;
					}
				case 6:
					
					System.out.println("Thank you !!!!");
					System.exit(0);
					default:System.out.println("Invalid choice");
					
				}
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		jdbcApp5 obj= new jdbcApp5();
		obj.patientOperation();
	}
}

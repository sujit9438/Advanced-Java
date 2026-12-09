package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;
import java.util.Scanner;

public class jdbcApp11 
{
	Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	static String sqlQuery1="update bank set BALANCE=BALANCE-? where ACC_NO=? and BALANCE>?";
	static String sqlQuery2="update bank set BALANCE=BALANCE+? where ACC_NO=?";
	static String sqlQuery3="select * from bank where ACC_NO=?";
	
	
	public Connection getCon()
	{
		Connection con = null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(DBurl,uName,pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	public void account()
	{
		
		try
		{
			Connection con=getCon();
			
			System.out.println("con.getAutoCommit() : "+con.getAutoCommit());
			con.setAutoCommit(false);
			System.out.println("con.getAutoCommit() : "+con.getAutoCommit());
			
			
			PreparedStatement pstmt1=con.prepareStatement(sqlQuery1);
			
			System.out.println("enter account no.");
			int no=Integer.parseInt(sc.nextLine());
			
			System.out.println("Enter amount for transation");
			int amount=Integer.parseInt(sc.nextLine());
			
			
			pstmt1.setInt(1, amount);
			pstmt1.setInt(2, no);
			pstmt1.setInt(3, amount);
			int rowCount1=pstmt1.executeUpdate();
			if(rowCount1==0)
			{
				con.rollback();
				
				throw new RuntimeException("Transfer failed , Invalid amount ");
			}
			else
			{
				Savepoint sp=con.setSavepoint();
				PreparedStatement pstmt2=con.prepareStatement(sqlQuery2);
				
				System.out.println("Enter acc no. you want to transfer");
				int accno=Integer.parseInt(sc.nextLine());
				
				pstmt2.setInt(1, amount);
				pstmt2.setInt(2, accno);
				int rowCount2=pstmt2.executeUpdate();
				if(rowCount2==0)
				{
					con.rollback();
					
					throw new RuntimeException("Transaction failed");
				}
				else
				{
					System.out.println("Transaction completed");
					con.commit();
					System.out.println("Do you want to see the balance [y/n]");
					char ch=sc.next().charAt(0);
					
					switch(ch)
					{
					case 'Y','y':
						
						PreparedStatement pstmt3=con.prepareStatement(sqlQuery3);
						pstmt3.setInt(1, no);
						
						ResultSet rs=pstmt3.executeQuery();
						
						while(rs.next())
						{
							System.out.println(rs.getInt(1)+"  "+rs.getString(2)+" "+rs.getInt(3));
						}
						break;
					case 'n','N':
						System.out.println("Thanks for visit!!!");
					break;
					default:
						System.out.println("Invalid input!!");
					
					}	
					
				}
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		jdbcApp11 obj=new jdbcApp11();
		obj.account();
	}
}
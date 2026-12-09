package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;

public class jdbcApp10 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	static String sqlQuery1="update trainseatavailability set AVAILABLE_SEAT=AVAILABLE_SEAT-1 where TRAIN_ID=? and  JOURNEY_DATE=? and CLASS=? and AVAILABLE_SEAT>0";
	static String sqlQuery2="insert into bookingdetails values(?,?,?,?,?)";
	static String sqlQuery3="select PAYMENT_STATUS from customerpayment where CUSTOMER_ID=? ";
	static String sqlQuery4="update bookingdetails set STATUS='Confirmed' where BOOKING_ID=?";
	public Connection getCon()
	{
		Connection con=null;
		
		try
		{
			Class.forName(driver);
			 con=DriverManager.getConnection(DBurl, uName, pwd);
			 System.out.println("Connection created");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	
	void bookTicket()
	{
		System.out.println("Implementing Transaction management");
		try
		{
			Connection con=getCon();
			System.out.println("con.getAutoCommit() : "+con.getAutoCommit());
			con.setAutoCommit(false);
			System.out.println("con.getAutoCommit() : "+con.getAutoCommit());
			
			
			PreparedStatement pstmt1=con.prepareStatement(sqlQuery1);
			
			pstmt1.setString(1, "12345");
			pstmt1.setString(2, "2024-10-10");
			pstmt1.setString(3, "Sleeper");
			
			int rowCoun1=pstmt1.executeUpdate();
			if(rowCoun1==0)
			{
				throw new RuntimeException("Seat not locked!!!!");
			}
			System.out.println("Seat locked and waitting for payment confirgrations");
			Savepoint sp=con.setSavepoint();
			
			PreparedStatement pstmt2=con.prepareStatement(sqlQuery2);
			
			pstmt2.setString(1,"B101" );
			pstmt2.setString(2,"12345" );
			pstmt2.setString(3,"C123" );
			pstmt2.setInt(4,15 );
			pstmt2.setString(5, "Payment Pending");
			
			int rowCount2=pstmt2.executeUpdate();
			if(rowCount2==0)
				throw new RuntimeException("Booking Failed");
			
			System.out.println("Checking payment data....");
			
			PreparedStatement pstmt3=con.prepareStatement(sqlQuery3);
			
			pstmt3.setString(1, "C123");
			
			ResultSet rs1=pstmt3.executeQuery();
			String status ="Failed";
			if(rs1.next())
			{
				status=rs1.getString(1);
			}
			if(status.equals("Pending"))
			{
				PreparedStatement pstmt4=con.prepareStatement(sqlQuery4);
				pstmt4.setString(1, "B101");
				int rowCount3=pstmt4.executeUpdate();
				if(rowCount3==0)
				{
					throw new RuntimeException("Critical Error");
				}
				
				System.out.println("Seat Confirmend");
				System.out.println("Booking Done");
				con.commit();
			}
			else
			{
				System.out.println("Transaction Failed!!");
				System.out.println("Rolling back to the last SavePoint");
				con.rollback(sp);
				con.commit();
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	public static void main(String[] args) {
		new jdbcApp10().bookTicket();
	}
}

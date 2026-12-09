package com.pack1;

import java.sql.Connection;

public class jdbcApp13 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	void meth1()
	{
		System.out.println("Intialization Connection poll");
		ConnectionPool cp= new ConnectionPool(driver, DBurl, uName, pwd);
		cp.con_Initialization();
		
		System.out.println("---------User 1 -----------");
		Connection con1=cp.con_aqualizations();
		System.out.println("After Assigning object to user 1 : "+cp.v.size());
		
		System.out.println("---------User 2 -----------");
		Connection con2=cp.con_aqualizations();
		System.out.println("After Assigning object to user 1 : "+cp.v.size());
		
		System.out.println("---------User 3 -----------");
		Connection con3=cp.con_aqualizations();
		System.out.println("After Assigning object to user 1 : "+cp.v.size());
		
		cp.con_return(con1);
		cp.con_return(con2);
		cp.con_return(con3);
	}
	public static void main(String[] args) {
		new jdbcApp13().meth1();
	}
}

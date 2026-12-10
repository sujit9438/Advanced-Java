package com.pack1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Scanner;

import javax.sql.RowSetMetaData;
import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class jdbcApp14 
{
	Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String dbUrl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	static String sqlQuery1="SELECT EFNAME , ELNAME FROM EMPLOYEE WHERE EID=?";
	
	
	
	
	void meth1()
	{
		try
		{
			Class.forName(driver);
			Connection con=DriverManager.getConnection(dbUrl, uName, pwd);
			
			DatabaseMetaData dmtd=con.getMetaData();
			System.out.println(dmtd.getDatabaseProductName());
			System.out.println(dmtd.getDatabaseProductVersion());
			System.out.println(dmtd.getDriverName());
			System.out.println(dmtd.supportsStoredProcedures());
			System.out.println("Driver Version: " +
		            dmtd.getDriverVersion());
			
			
			System.out.println("=====================");
			
			PreparedStatement pstmt=con.prepareStatement(sqlQuery1);
			
			ParameterMetaData pmtd=pstmt.getParameterMetaData();
			System.out.println(pmtd.getParameterCount());
			System.out.println(pmtd.getParameterType(1));
			System.out.println(pmtd.getParameterMode(1));
			System.out.println(pmtd.isNullable(1));
			
			
			
			System.out.println("=======================================");
			
			pstmt.setString(1, "6");
			ResultSet rs=pstmt.executeQuery();
			
			ResultSetMetaData rsmtd=rs.getMetaData();
			System.out.println(rsmtd.getColumnCount());
			System.out.println(rsmtd.getColumnName(1));
			System.out.println(rsmtd.getColumnDisplaySize(1));
			System.out.println(rsmtd.isAutoIncrement(1));
			
			System.out.println("=========================");
			
			RowSetFactory rsf=RowSetProvider.newFactory();
			CachedRowSet crs=rsf.createCachedRowSet();	
			crs.setUrl(dbUrl);
			crs.setUsername(uName);
			crs.setPassword(pwd);
			crs.populate(rs);
			
			RowSetMetaData rsmtd1 =(RowSetMetaData) crs.getMetaData();
			System.out.println(rsmtd1.getColumnCount());
			System.out.println(rsmtd1.getColumnClassName(1));
			System.out.println(rsmtd1.getColumnType(1));
					
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		new jdbcApp14().meth1();
	}
}

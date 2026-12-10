package AdvancedLabTask;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class MetaData 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String dbUrl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	public Connection getCon()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(dbUrl, uName, pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
	public void dataBaseMetaData()
	{
		System.out.println("DATABASE METADATA");
		try
		{
			Connection con=getCon();
			
			DatabaseMetaData dbmd=con.getMetaData();
			
//			System.out.println(dbmd.getDatabaseProductName());
//			System.out.println(dbmd.getDatabaseProductVersion());
//			System.out.println(dbmd.getDatabaseMajorVersion());
//			System.out.println(dbmd.getDatabaseMinorVersion());
//			System.out.println(dbmd.getDriverName());
//			System.out.println(dbmd.getDriverVersion());
//			System.out.println(dbmd.getDriverMajorVersion());
//			System.out.println(dbmd.getDriverMinorVersion());
//			System.out.println(dbmd.getURL());
//			System.out.println(dbmd.getUserName());
			
			// 9 & 10. Call getTables() for the current catalog/schema, filtering for TABLE (and optionally VIEW)
			ResultSet rs = dbmd.getTables(
			    con.getCatalog(),               // Current catalog (null in Oracle)
			    con.getSchema(),                // Current schema (or use uName.toUpperCase())
			    "%",                            // Match all table names
			    new String[]{"TABLE", "VIEW"}   // Include tables and views (use new String[]{"TABLE"} for tables only)
			);

			// 11. Iterate through the returned ResultSet
			while (rs.next()) {
			    String tableName = rs.getString("TABLE_NAME");
			    String tableType = rs.getString("TABLE_TYPE");

			    // 12. Display each table name and its table type
			    System.out.println("Table Name: " + tableName + " | Table Type: " + tableType);
			}

		
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		MetaData obj= new MetaData();
		obj.dataBaseMetaData();
	}
}


package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Vector;

public class ConnectionPool 
{
	private String driver,dbUrl,dbUname,dbPwd;
	
	Vector<Connection> v=new Vector<Connection>();

	public ConnectionPool(String driver, String dbUrl, String dbUname, String dbPwd) 
	{
		this.driver = driver;
		this.dbUrl = dbUrl;
		this.dbUname = dbUname;
		this.dbPwd = dbPwd;
	}
	void con_Initialization()
	{
		System.out.println("Creating 5 connection object");
		System.out.println("Before : "+v.size());
		while(v.size()<5)
		{
			try
			{
				Class.forName(driver);
				Connection con=DriverManager.getConnection(dbUrl, dbUname, dbPwd);
				v.addElement(con);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
	public Connection con_aqualizations()
	{
		System.out.println("Assiging aConnection object");
		Connection con=null;
		con=v.get(0);
		v.remove(0);
		return con;
		
	}
	public void con_return(Connection con)
	{
		System.out.println("Adding connection object to vector");
		v.addElement(con);
		System.out.println("After adding the returninh onject");
		for(Object data:v)
		{
			System.out.println(data);
		}
	}
	
}

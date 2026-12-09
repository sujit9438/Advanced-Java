package com.pack1;

import java.util.Scanner;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class jdbcApp8 
{
	Scanner sc = new Scanner(System.in);
	static String dbUrl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	void meth1()
	{
		try
		{
			RowSetFactory rsf=RowSetProvider.newFactory();
			JdbcRowSet jrs=rsf.createJdbcRowSet();
			jrs.setUrl(dbUrl);
			jrs.setUsername(uName);
			jrs.setPassword(pwd);
			jrs.setCommand("SELECT * FROM STUDENT");
			jrs.execute();
			
			jrs.afterLast();
			while(jrs.previous())
			{
				System.out.println(jrs.getString(1)+"  "+jrs.getString(2)+"  "+jrs.getString(3)+"  "+jrs.getInt(4));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void meth2()
	{
		System.out.println("Method 2 implementing cashed row set");
		try
		{
			RowSetFactory rsf=RowSetProvider.newFactory();
			CachedRowSet crs=rsf.createCachedRowSet();
			crs.setUrl(dbUrl);
			crs.setUsername(uName);
			crs.setPassword(pwd);
			crs.setCommand("SELECT * FROM EMPLOYEE");
			crs.execute();
			
			System.out.println("Enter employee id");
			String id=sc.nextLine();
			System.out.println("Enter employee salary");
			int salary=Integer.parseInt(sc.nextLine());
			
			while(crs.next())
			{
				if(id.equals(crs.getString(1)))
				{
					crs.updateInt(4, salary);
					crs.updateRow();
					crs.acceptChanges();
					System.out.println("Data update");
				}
				System.out.println("Do you want to view data [Y/N]");
	             char choice = sc.nextLine().charAt(0);

	             if (choice == 'Y' || choice == 'y')
	             {
	                 System.out.println(crs.getString(2) + "    " + crs.getInt(4));
	             }
	             else
	             {
	                 System.out.println("Thank you");
	             }	
				
			}
			
			 
			
		}
		catch(Exception e)
		{
			
		}
	}
	public static void main(String[] args) {
		new jdbcApp8().meth2();
	}
}

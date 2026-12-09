package AdvancedLabTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Student_Nagigation 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	static String sqlQ1="SELECT * FROM STUDENT"; 
	
	Connection getCoin()
	{
		Connection con= null;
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
	void meth1()
	{
		Connection con=getCoin();
		try
		{
			 Statement stmt=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE , ResultSet.CONCUR_READ_ONLY);
			 
			ResultSet rs=stmt.executeQuery(sqlQ1);
			
			while(rs.next())
			{
				System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			}
			System.out.println("<===========================================>");
			
			if(rs.last())
			{
				System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			}
			System.out.println("<===========================================>");
			rs.afterLast();
			while(rs.previous())
			{
				System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			}
			System.out.println("<===========================================>");
			if(rs.first())
			{
				System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			}
			System.out.println("<===========================================>");
			if(rs.last())
			{
				System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			}
			System.out.println("<===========================================>");
			rs.absolute(4);
			System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			System.out.println("<===========================================>");
			rs.absolute(-2);
			System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			System.out.println("<===========================================>");
			rs.relative(1);
			System.out.println(rs.getString(1)+"  "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getInt(4));
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		new Student_Nagigation().meth1();
	}
}

package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class jdbcApp6 
{
	static Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uname="sujit";
	static String pwd="Sujit123";
	static Connection getCoin()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(DBurl,uname,pwd);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return con;
	}
//	public void operation()
//	{
//		try
//		{
//			Connection con=jdbcApp6.getCoin();
//			
//			PreparedStatement ps1=con.prepareStatement("INSERT INTO LIBRARY VALUES(?,?,?,?,?)");
//			PreparedStatement ps2=con.prepareStatement("SELECT * FROM LIBRARY WHERE BOOKID=?");
//			PreparedStatement ps3=con.prepareStatement("DELETE LIBRARY WHERE BOOKID=?");
//			PreparedStatement ps4=con.prepareStatement("SELECT * FROM LIBRARY ");
//			
//			System.out.println("Operations Details");
//			System.out.println("1)Adding data \n2)Retriving data \n3) Delete the data \n4)Display the Result");
//			int choice=Integer.parseInt(sc.nextLine());
//			switch(choice)
//			{
//			case 1:
//				System.out.println("Enter book id");
//				String bookid=sc.nextLine();
//				System.out.println("Enter book name ");
//				String bookName=sc.nextLine();
//				System.out.println("Enter author name");
//				String author=sc.nextLine();
//				System.out.println("Enter book type");
//				String type=sc.nextLine();
//				System.out.println("Enter book values");
//				int price=Integer.parseInt(sc.nextLine());
//				
//				ps1.setString(1, bookid);
//				ps1.setString(2, bookName);
//				ps1.setString(3, author);
//				ps1.setString(4, type);
//				ps1.setInt(5, price);
//				
//				int rowCount=ps1.executeUpdate();
//				if(rowCount==1)
//				{
//					System.out.println(bookid+" Inserted sucessfully");
//				}
//				else
//				{
//					System.out.println("Not sucessfully inserted");
//				}
//				break;
//			case 2:
//				System.out.println("Enter Book id");
//				String bookId=sc.nextLine();
//				ps2.setString(1, bookId);
//				ResultSet rs=ps2.executeQuery();
//				if(rs.next())
//				{
//					System.out.println(rs.getString(1)+" "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getString(4)+"  "+rs.getString(5));
//				}
//				break;
//			case 3:
//				System.out.println("Enter book id ");
//				String bookId2=sc.nextLine();
//				ps3.setString(1, bookId2);
//				int rowCount2=ps3.executeUpdate();
//				
//				if(rowCount2==1)
//				{
//					System.out.println(bookId2+" Delete sucessfully");
//				}
//				else
//				{
//					System.out.println("Not sucessfully Delete");
//				}
//				break;
//			case 4:
//				ResultSet rs2=ps4.executeQuery();
//				while(rs2.next())
//				{
//					System.out.println(rs2.getString(1)+" "+rs2.getString(2)+"  "+rs2.getString(3)+"  "+rs2.getString(4)+"  "+rs2.getString(5));
//				}
//				break;
//				
//				default:
//					System.out.println("Enter valid input");
//				
//				
//			}
//			
//			
//		}
//		catch(Exception e)
//		{
//			e.printStackTrace();
//		}
//		
//	}
	
	public void addingData()
	{
		try
		{
			Connection con=getCoin();
			PreparedStatement ps1=con.prepareStatement("INSERT INTO LIBRARY VALUES(?,?,?,?,?)");
			
			System.out.println("Enter book id");
			String bookid=sc.nextLine();
			System.out.println("Enter book name ");
			String bookName=sc.nextLine();
			System.out.println("Enter author name");
			String author=sc.nextLine();
			System.out.println("Enter book type");
			String type=sc.nextLine();
			System.out.println("Enter book values");
			int price=Integer.parseInt(sc.nextLine());
			
			ps1.setString(1, bookid);
			ps1.setString(2, bookName);
			ps1.setString(3, author);
			ps1.setString(4, type);
			ps1.setInt(5, price);
			
			int rowCount=ps1.executeUpdate();
			if(rowCount==1)
			{
				System.out.println(bookid+" Inserted sucessfully");
			}
			else
			{
				System.out.println("Not sucessfully inserted");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void retriveData()
	{
		try
		{
			Connection con=getCoin();
			PreparedStatement ps2=con.prepareStatement("SELECT * FROM LIBRARY WHERE BOOKID=?");
			
			System.out.println("Enter Book id");
			String bookId=sc.nextLine();
			ps2.setString(1, bookId);
			ResultSet rs=ps2.executeQuery();
			if(rs.next())
			{
				System.out.println(rs.getString(1)+" "+rs.getString(2)+"  "+rs.getString(3)+"  "+rs.getString(4)+"  "+rs.getString(5));
			}
			else
			{
				System.out.println("Invalid ID");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}
	void deleteData()
	{
		try
		{
			Connection con=getCoin();
			PreparedStatement ps3=con.prepareStatement("DELETE LIBRARY WHERE BOOKID=?");
			
			System.out.println("Enter book id ");
			String bookId2=sc.nextLine();
			ps3.setString(1, bookId2);
			int rowCount2=ps3.executeUpdate();
			
			if(rowCount2==1)
			{
				System.out.println(bookId2+" Delete sucessfully");
			}
			else
			{
				System.out.println("Not sucessfully Delete");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void displayData()
	{
		try
		{
			Connection con=getCoin();
			PreparedStatement ps4=con.prepareStatement("SELECT * FROM LIBRARY ");
			ResultSet rs2=ps4.executeQuery();
			while(rs2.next())
			{
				System.out.println(rs2.getString(1)+" "+rs2.getString(2)+"  "+rs2.getString(3)+"  "+rs2.getString(4)+"  "+rs2.getString(5));
			}
			

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		jdbcApp6 obj= new jdbcApp6();
		while(true)
		{
			System.out.println("1) Adding data \n2) Retriving data \n3) Delete the data \n4) Display the Result \n5) EXIT ");
			int choice=Integer.parseInt(sc.nextLine());
			switch(choice)
			{
			case 1:obj.addingData();break;
			case 2:obj.retriveData();break;
			case 3:obj.deleteData();break;
			case 4:obj.displayData();break;
			case 5:
				System.out.println("Thank you !!!!");
				System.exit(0);
			default:System.out.println("Invalid choice !!!!");
			}
		}
	}
}






















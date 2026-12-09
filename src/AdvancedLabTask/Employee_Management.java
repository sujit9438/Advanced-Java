package AdvancedLabTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class Employee_Management 
{
	 static Scanner sc = new Scanner(System.in);
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	static Connection getCon()
	{
		Connection con=null;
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
	void addEmployee()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstm1=con.prepareStatement("INSERT INTO EMPLOYEE_DB VALUES(?,?,?,?,?,?)");
			System.out.println("Enter employee id");
			int empId1=Integer.parseInt(sc.nextLine());
			System.out.println("Enter namne");
			String name=sc.nextLine();
			System.out.println("Enter age");
			int age1=Integer.parseInt(sc.nextLine());
			System.out.println("Enter department");
			String department=sc.nextLine();
			System.out.println("Enter salary");
			double salary=Double.parseDouble(sc.nextLine());
			System.out.println("Enter email");
			String email=sc.nextLine();
			
			pstm1.setInt(1, empId1);
			pstm1.setString(2, name);
			pstm1.setInt(3, age1);
			pstm1.setString(4, department);
			pstm1.setDouble(5, salary);
			pstm1.setString(6, email);
			
			int rowCount=pstm1.executeUpdate();
			if(rowCount==1)
			{
				System.out.println("Data Insert Successfully");
			}
			else
			{
				System.out.println("Not Insert");
			}

			

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void showData()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstm2=con.prepareStatement("SELECT * FROM EMPLOYEE_DB");
			
			ResultSet rs1=pstm2.executeQuery();
			while(rs1.next())
			{
				System.out.println(rs1.getInt(1)+"  "+rs1.getString(2)+"  "+rs1.getInt(3)+"  "+rs1.getString(4)+"  "+rs1.getDouble(5)+"  "+rs1.getString(6));
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void searchEmployee()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstm3=con.prepareStatement("SELECT * FROM EMPLOYEE_DB WHERE EMP_ID=?");
			
			System.out.println("Enter emp ID");
			int empid1=Integer.parseInt(sc.nextLine());
			
			pstm3.setInt(1, empid1);
			
			ResultSet rs2=pstm3.executeQuery();
			
			if(rs2.next())
			{
				System.out.println(rs2.getInt(1)+"  "+rs2.getString(2)+"  "+rs2.getInt(3)+"  "+rs2.getString(4)+"  "+rs2.getDouble(5)+"  "+rs2.getString(6));
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void updateEmployee()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstm4=con.prepareStatement("UPDATE EMPLOYEE_DB SET SALARY=? WHERE EMP_ID=?");
			
			System.out.println("Enter emp ID");
			int empid2=Integer.parseInt(sc.nextLine());
			System.out.println("Enter salary");
			Double salary2=Double.parseDouble(sc.nextLine());
			
			pstm4.setDouble(1, salary2);
			pstm4.setInt(2, empid2);
			
			
			int rowCount2=pstm4.executeUpdate();
			
			if(rowCount2==1)
			{
				System.out.println(empid2+"  Update Successfully");
			}
			else
			{
				System.out.println("Not Update");
			}

			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void deleteEmployee()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstm5=con.prepareStatement("DELETE EMPLOYEE_DB WHERE EMP_ID=?");
			
			System.out.println("Ebnter emp ID");
			int empid3=Integer.parseInt(sc.nextLine());
			
			pstm5.setInt(1, empid3);
			
			int rowCount3=pstm5.executeUpdate();
			if(rowCount3==1)
			{
				System.out.println(empid3+"  Delete Successfully");
			}
			else
			{
				System.out.println("Not Delete");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void highestPayEmp()
	{
		try
		{
			Connection con=getCon();
			PreparedStatement pstm6=con.prepareStatement("SELECT * FROM EMPLOYEE_DB WHERE SALARY = (SELECT MAX(SALARY) FROM EMPLOYEE_DB)");
			
			ResultSet rs3=pstm6.executeQuery();
			
			if(rs3.next())
			{
				System.out.println(rs3.getInt(1)+"  "+rs3.getString(2)+"  "+rs3.getString(4)+"  "+rs3.getDouble(5));
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	void findEmp()
	{
		try
		{

			Connection con=getCon();
			PreparedStatement pstm7=con.prepareStatement("SELECT * FROM EMPLOYEE_DB WHERE DEPARTMENT =?");
			
			System.out.println("Enter dept name");
			String dept=sc.nextLine();
			
			pstm7.setString(1, dept);
			
			ResultSet rs4=pstm7.executeQuery();
			
			while(rs4.next())
			{
				System.out.println(rs4.getInt(1)+"  "+rs4.getString(2)+"  "+rs4.getInt(3)+"  "+rs4.getString(4)+"  "+rs4.getDouble(5)+"  "+rs4.getString(6));
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args)
	{
		Employee_Management obj= new Employee_Management();
		
		while(true)
		{
			System.out.println("1) Add Employee \n2) View All Employees \n3) Search Employee \n4) Update Employee \n5) Delete Employee \n6) Find Highest-Paid Employee \n7)  Find Employees by Department \n8) EXIT");
			int choice=Integer.parseInt(sc.nextLine());
			switch(choice)
			{
			case 1:obj.addEmployee();break;
			case 2:obj.showData();break;
			case 3:obj.searchEmployee();break;
			case 4:obj.updateEmployee();break;
			case 5:obj.deleteEmployee();break;
			case 6:obj.highestPayEmp();break;
			case 7:obj.findEmp();break;
			case 8:
				System.out.println("Thank you !!!");
				System.exit(0);
				
			default:System.out.println("Invalid Input");	
			}
		}
		
		
	}
	
	
}

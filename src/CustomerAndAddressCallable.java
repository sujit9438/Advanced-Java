import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

class CustomerAndAddressCallable 
{
	static String driver="oracle.jdbc.OracleDriver";
	static String DBurl="jdbc:oracle:thin:@localhost/freepdb1";
	static String uName="SUJIT";
	static String pwd="Sujit123";
	
	Scanner sc = new Scanner(System.in);
	
	void meth1()
	{
		System.out.println("Implementing callable statement in Customer and Address");
		try
		{
			Class.forName(driver);
			Connection con= DriverManager.getConnection(DBurl, uName, pwd);
			CallableStatement cstmt=con.prepareCall("{call RegisterCustomer(?,?,?,?,?,?,?,?)}");
			
			System.out.println("Enter Customer ID");
			int cId=Integer.parseInt(sc.nextLine());
			System.out.println("Enter Customer name");
			String cName=sc.nextLine();
			System.out.println("Enter Customer email");
			String email=sc.nextLine();
			System.out.println("Enter Customer phone");
			String phone=sc.nextLine();
			
			System.out.println("Enter Address ID");
			int aId=Integer.parseInt(sc.nextLine());
			System.out.println("Enter Address city");
			String city=sc.nextLine();
			System.out.println("Enter Address state");
			String state=sc.nextLine();
			System.out.println("Enter Address pincode");
			int pincode=Integer.parseInt(sc.nextLine());
			
			
			cstmt.setInt(1, cId);
			cstmt.setString(2, cName);
			cstmt.setString(3, email);
			cstmt.setString(4, phone);
			cstmt.setInt(5, aId);
			cstmt.setString(6, city);
			cstmt.setString(7, state);
			cstmt.setInt(8, pincode);
			
			boolean flag=cstmt.execute();
			
			if(flag)
			{
				System.out.println("Customer and address details not inserted successfully.");
			}
			else
			{
				System.out.println("Customer and address details inserted successfully.");
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		new CustomerAndAddressCallable().meth1();
	}
}

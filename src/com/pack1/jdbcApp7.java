package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class jdbcApp7
{
    Scanner sc = new Scanner(System.in);

    static String driver = "oracle.jdbc.OracleDriver";
    static String DBurl  = "jdbc:oracle:thin:@localhost/freepdb1";
    static String uNmae  = "SUJIT";
    static String pwd    = "Sujit123";

    static String sql1 = "SELECT * FROM EMPLOYEE";
    static String sql2 = "SELECT EID, EFNAME, ESAL FROM EMPLOYEE";

    Connection getCoin()
    {
        Connection con = null;
        try
        {
            Class.forName(driver);
            con = DriverManager.getConnection(DBurl, uNmae, pwd);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return con;
    }

    void meth1()
    {
        System.out.println("Printing ResultSet Types & modes");

        System.out.println(ResultSet.TYPE_FORWARD_ONLY);
        System.out.println(ResultSet.TYPE_SCROLL_INSENSITIVE);
        System.out.println(ResultSet.TYPE_SCROLL_SENSITIVE);

        System.out.println(ResultSet.CONCUR_READ_ONLY);
        System.out.println(ResultSet.CONCUR_UPDATABLE);
    }

    void meth2()
    {
        System.out.println("Implementing Scrollable ResultSet on statement ====> ReadOnly");
        Connection con = getCoin();

        try
        {
            Statement stmt = con.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY);

            ResultSet rs = stmt.executeQuery(sql1);

            rs.afterLast();
            while (rs.previous())
            {
                System.out.println(rs.getString(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4) + "  " + rs.getString(5));
            }
            System.out.println("================================================");

            while (rs.next())
            {
                System.out.println(rs.getString(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4) + "  " + rs.getString(5));
            }
            System.out.println("================================================");

            rs.absolute(-5);
            System.out.println(rs.getString(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4) + "  " + rs.getString(5));
            System.out.println("================================================");

            rs.relative(3);
            System.out.println(rs.getString(1) + "  " + rs.getString(2) + "  " + rs.getString(3) + "  " + rs.getInt(4) + "  " + rs.getString(5));

            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    void meth3()
    {
        System.out.println("Implementing Scrollable ResultSet on statement ====> updatable");
        Connection con = getCoin();

        try
        {
            Statement stmt = con.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE);

            ResultSet rs = stmt.executeQuery(sql2);

            System.out.println("Enter eid");
            String eid = sc.nextLine();

            System.out.println("Enter salary");
            int salary = Integer.parseInt(sc.nextLine());

            boolean found = false;

            while (rs.next())
            {
               
                if (eid.equals(rs.getString(1)))
                {
                    rs.updateInt(3, salary);
                    rs.updateRow();
                    System.out.println("Data Updated");
                    found = true;

                    System.out.println("Do you want to view data [Y/N]");
                    char choice = sc.nextLine().charAt(0);

                    if (choice == 'Y' || choice == 'y')
                    {
                        System.out.println(rs.getString(2) + "    " + rs.getInt(3));
                    }
                    else
                    {
                        System.out.println("Thank you");
                    }
                    break;
                }
            }

            if (!found)
            {
                System.out.println("Employee not found");
            }

            con.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args)
    {
        new jdbcApp7().meth3();
    }
}
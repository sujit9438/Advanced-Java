package com.pack1;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

public class EmployeeSort {

    static class Employee {
        int eid;
        String ename;
        int esal;

        Employee(int eid, String ename, int esal) {
            this.eid = eid;
            this.ename = ename;
            this.esal = esal;
        }

        @Override
        public String toString() {
            return String.format("%-5d %-15s %d", eid, ename, esal);
        }
    }

    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521/freepdb1";
        String user = "sujit";
        String password = "Sujit123";

        List<Employee> list = new ArrayList<>();

        // Only one query is used
        String query = "SELECT * FROM EMPLOYEE";

        try (Connection con = DriverManager.getConnection(url, user, password);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getInt(4)));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        // Ascending order by salary
        list.sort(Comparator.comparingInt((Employee e) -> e.esal));
        System.out.println("---- Ascending Order (by Salary) ----");
        System.out.println( "EID    ENAME          ESAL");
        list.forEach(System.out::println);

        // Descending order by salary
        list.sort(Comparator.comparingInt((Employee e) -> e.esal).reversed());
        System.out.println("\n---- Descending Order (by Salary) ----");
        System.out.println( "EID    ENAME          ESAL");
        list.forEach(System.out::println);
    }
}
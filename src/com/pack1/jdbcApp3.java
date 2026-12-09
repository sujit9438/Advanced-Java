
package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class jdbcApp3 {

    String driver = "oracle.jdbc.OracleDriver";
    String DBurl = "jdbc:oracle:thin:@localhost/freepdb1";
    String uname = "sujit";
    String pwd = "Sujit123";

    void connect() 
    {

        ArrayList<Integer> a = new ArrayList<>();

        try {

            Class.forName(driver);

            Connection con = DriverManager.getConnection(DBurl, uname, pwd);

            Statement stm = con.createStatement();

            ResultSet rs = stm.executeQuery("SELECT * FROM EMPLOYEE");

            for (int i = 0; i < 5; i++) {

                if (rs.next()) {
                    Integer b = rs.getInt(4);
                    a.add(b);
                } 
               else 
                {
                    break;
                }
            }

           
        } catch (Exception e) {
            e.printStackTrace();
        }

        Collections.sort(a);

        System.out.println(a);
        
        Collections.sort(a, Collections.reverseOrder());
        System.out.println(a);
    }

    public static void main(String[] args) {

        jdbcApp3 obj = new jdbcApp3();
        obj.connect();
    }
}

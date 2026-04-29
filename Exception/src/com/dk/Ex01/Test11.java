package com.dk.Ex01;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Test11 {
    public static void main(String[] args) {
        m7();

        //System.out.println(m9());
    }

    // Case #1: Local variable declaration
    static void m1(){
        int a = 0;
        try {
            a = 10;
            System.out.println(a);
        } catch(ArithmeticException e) {
            System.out.println(a);
        } finally {
            System.out.println(a);
        }
        System.out.println(a);
    }

    // Case #2: Declaring LV before try, initializing inside try
    static void m2() {
        int a = 0;
        try {
            a = 10;
            System.out.println(a);
        } catch(ArithmeticException e) {
            System.out.println(a);
        }
        System.out.println(a);
    }

    static void m3() {
        int a = 0;
        try {
            a = 10;
            //a = 10/0;
            //a = Integer.parseInt("a");

            System.out.println(a);
        } catch(ArithmeticException e) {
            a = 20;
            System.out.println(a);
        }
        System.out.println(a);
    }

    static void m4() {
        int a = 0;
        try {
            a = 10;
            System.out.println(a);
        } catch(ArithmeticException e) {
            a = 20;
            System.out.println(a);
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println(a);
        }
        System.out.println(a);
    }

    static void m5() {
        int a = 0;
        try {
            a = 10;
            System.out.println(a);
        } catch(ArithmeticException e) {
            a = 20;
            System.out.println(a);
        } finally {
            System.out.println(a);
        }
        System.out.println(a);
    }

    static void m6() {
        int a = 0;
        try {
            a = 10;
            System.out.println(a);
        } catch(ArithmeticException e) {
            System.out.println(a);
        } finally {
            System.out.println(a);
        }
        System.out.println(a);
    }

    static void m7() {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                return; // Stop execution if driver is not found
            }

            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:orcl", "hknit11am", "123");

            stmt = con.createStatement();
            rs = stmt.executeQuery("SELECT * FROM emp");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

        } catch(SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if(rs != null) rs.close();
            } catch(SQLException e) { }

            try {
                if(stmt != null) stmt.close();
            } catch(SQLException e) { }

            try {
                if(con != null) con.close();
            } catch(SQLException e) { }
        }
    }

    

    static int m8() {
        try {
            return 10;
        } catch(ArithmeticException e) {
            return 20;
        }
    }

    static int m9() {
        try {
            return 10;
        } catch(ArithmeticException e) {
            return 20;
        }
    }

    static int m10() {
        try {
            return 10;
        } catch(ArithmeticException e) {
            return 20;
        }
    }

    static int m11() {
        try {
            return 10;
        } catch(ArithmeticException e) {
            return 20;
        } finally {
            System.out.println("Hi");
        }
    }

    static int m12() {
        int res = 0;
        try {
            res = 10;
        } catch(ArithmeticException e) {
            res = 20;
        }
        System.out.println("Hi");
        return res;
    }
}

package com.jdbc;

import java.sql.*;
class JDBC {
	    public static void main(String[] args) throws Exception {

	        Class.forName("oracle.jdbc.driver.OracleDriver");

	        Connection con = DriverManager.getConnection(
	            "jdbc:oracle:thin:@localhost:1521:xe",
	            "scott",
	            "tiger"
	        );

	        Statement stmt = con.createStatement();

	        ResultSet rs = stmt.executeQuery("SELECT * FROM food_customer");

	        while(rs.next()) {
	            System.out.println(rs.getInt(1) + " " + rs.getString(2));
	        }

	        con.close();
	    }
	}


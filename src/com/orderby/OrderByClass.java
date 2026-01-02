package com.orderby;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OrderByClass {
	static final String QUERY = "select * from emp order by ename";

	public static void main(String[] args) {
		try (Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/selenium_test_base", "root",
				"Coforge@123456"); 
			Statement smt = con.createStatement(); 
			ResultSet rs = smt.executeQuery(QUERY);) {
			while (rs.next()) {
				System.out.println(rs.getString("ename"));
			}
			rs.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Statement Executed Successfully!!!!");

	}

}

package com.crudoperator;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Read {
	public static void main(String[] args) {
		System.out.println("main method started");
		        try (Connection con = CreateDbconnection.getConnection()){
		        	
		            Statement st = con.createStatement();
		            ResultSet rs = st.executeQuery( "SELECT * FROM student");
		            while (rs.next()) {
		                System.out.println(rs.getInt("studno") + " " + rs.getString("studname") + " " + rs.getInt("marks")+" "+ rs.getString("branch"));
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
		}

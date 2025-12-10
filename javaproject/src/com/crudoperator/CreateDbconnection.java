
package com.crudoperator;
import java.sql.*;

public class CreateDbconnection {
    public static Connection getConnection()  {
    		try {
    		//loading the driver
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		//connection establish
    		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/b62","root","root");
    		
    		int ps = 0;
			
			if(ps>0) {
    			System.out.println("rows insterted");
    		}
    		else {
    			System.out.println("no rows insterted");
    		}
    		
    		}
    		catch(Exception e) {
    			System.out.println(e);
    			}
			return null;
		
    }
}
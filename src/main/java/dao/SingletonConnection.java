package dao;

import java.sql.*;

public class SingletonConnection {

	private static Connection connection;
	
	private SingletonConnection()
	{
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/gestproduit2026", "root", "");
			} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
	
	public static Connection getInstance() {
	    if (connection == null) {
	        new SingletonConnection();
	        System.out.println("Database connected successfully!");
	    }
	    return connection;
	}
	
}
	

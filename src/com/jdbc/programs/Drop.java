package com.jdbc.programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Drop {
	static final String jdbcurl="jdbc:mysql://localhost:3306/java";
	static final String username="root";
	static final String password="Sowmya@3";	

		public static void main(String[] args) {
	
			try(Connection connection =
					DriverManager.getConnection(jdbcurl, username, password);
					Statement statement = connection.createStatement()) {
				String sqlQuery = "drop table employee";
				statement.executeUpdate(sqlQuery);
				System.out.println("Table Deleted Sucessfully ");
			}catch(SQLException e) {
				e.printStackTrace();
			}

		}

	}



package com.jdbc.programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Insertionexp {
	static final String jdbcurl="jdbc:mysql://localhost:3306/java";
	static final String username="root";
	static final String password="Sowmya@3";
		public static void main(String[] args) {

		 try (
		            Connection connection = DriverManager.getConnection(jdbcurl, username, password);
		            Statement statement = connection.createStatement();
		            		Scanner sc = new Scanner(System.in)
		        ) {
			 System.out.print("Enter number of records: ");
			 int numberOfRecords = sc.nextInt();
			 for(int i = 0; i<numberOfRecords; i++) {
				 System.out.println("Enter Details of Records");
			 System.out.println("Enter Employee Number: ");
			 int number = sc.nextInt();
			 System.out.println("Enter Employee Name: ");
			 String name = sc.next();
			 System.out.println("Enter Employee Salary: ");
			 double salary = sc.nextDouble();
			 System.out.println("Enter Employee Address: ");
			 String address = sc.next();
			 
			 String sqlQuery = "insert into employee(eno,ename,esal,eaddr) values("
				        + number + ",'" + name + "'," + salary + ",'" + address + "')";
			 
			 int rowsAffected = statement.executeUpdate(sqlQuery);
			 if(rowsAffected==1) {
				 System.out.println(rowsAffected+"Record inserted successfully");
			 } else {
				 System.out.println("Record insertion failure");
			 }		  
		 }
		 } catch (SQLException e) {
			 e.printStackTrace();
		 }

	}
}

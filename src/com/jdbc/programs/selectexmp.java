package com.jdbc.programs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class selectexmp {
	static final String jdbcurl="jdbc:mysql://localhost:3306/java";
	static final String username="root";
	static final String password="Sowmya@3";
				    public static void main(String[] args) {
				    	String selectQuery = "select*from employee";

				        try (
				            Connection con = DriverManager.getConnection(jdbcurl, username, password);
				            Statement statement = con.createStatement();
				            	ResultSet resultSet = statement.executeQuery(selectQuery)){
				        	System.out.println("ENO\tENAME\tESAL\tEADDR");
				        	System.out.println("=========================");
				        	while(resultSet.next()) {
				        		int eno = resultSet.getInt(1);
				        		String ename = resultSet.getString(2);
				        	    double esal = resultSet.getDouble(3);
				        		String eaddr = resultSet.getString(4);
				        		System.out.println(eno+"\t"+ename+"\t"+esal+"\t"+eaddr);
				        	}

				        } catch (SQLException e) {
				            e.printStackTrace();
				        }
				}
			}


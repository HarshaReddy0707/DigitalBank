package com.bank.in;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Databaseutil {
	private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "HarshaReddy@0707";
    public static Connection getConnection() throws SQLException{
    	try {
            Class.forName("org.postgresql.Driver");

    		return DriverManager.getConnection(URL, USER, PASSWORD);
    	}catch(Exception ex) {
            throw new SQLException("PostgreSQL JDBC Driver not found.", ex);

    	}
    }

}
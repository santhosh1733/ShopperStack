package com.shopperstack.ecommerce.GenericUtility;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DatabaseUtility {
	FileUtility flib=new FileUtility(); 
	
	Driver driver;
	String dataBaseURI;
	Connection con;
public void connectToDataBase() throws SQLException, IOException {
	 driver=new Driver();
	DriverManager.registerDriver(driver);
	 con = DriverManager.getConnection(flib.getDataFromPropertyFile("DBURI"),flib.getDataFromPropertyFile("DB_USERNAME"),flib.getDataFromPropertyFile("DB_PASSWORD"));
}

public ResultSet getDataFromDataBase(String Query) throws SQLException, IOException {
	
	Statement statement = con.createStatement();
	ResultSet result = statement.executeQuery(Query);
	return result;
}

public void closeDataBase() throws SQLException, IOException 
{
	
	con.close();
}
}

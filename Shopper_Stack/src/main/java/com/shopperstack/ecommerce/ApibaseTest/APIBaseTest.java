package com.shopperstack.ecommerce.ApibaseTest;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.shopperstack.ecommerce.GenericUtility.DatabaseUtility;
import com.shopperstack.ecommerce.GenericUtility.ExcelUtility;
import com.shopperstack.ecommerce.GenericUtility.FileUtility;
import com.shopperstack.ecommerce.GenericUtility.JavaUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class APIBaseTest {
	
	public DatabaseUtility database=new DatabaseUtility();
	public FileUtility flib=new FileUtility();
	public JavaUtility java=new JavaUtility();
	public ExcelUtility excel=new ExcelUtility();
	public RequestSpecification spec;
	public ResponseSpecification responsespec;
	
	@BeforeTest
public void databaseconnection() throws SQLException, IOException {
	//database.connectToDataBase();
	String baseuri=flib.getDataFromPropertyFile("baseURi");
	System.out.println(baseuri);
	RequestSpecBuilder request=new RequestSpecBuilder();
	request.setBaseUri(baseuri)
	.setContentType(ContentType.JSON)
	.setRelaxedHTTPSValidation();
	 spec = request.build();
	 ResponseSpecBuilder response=new ResponseSpecBuilder();
    // response.expectContentType(ContentType.JSON);
     responsespec = response.build();
	
	 
}
	@AfterTest
	public void disConnectDatabase() throws SQLException, IOException {
	//database.closeDataBase();	
}}

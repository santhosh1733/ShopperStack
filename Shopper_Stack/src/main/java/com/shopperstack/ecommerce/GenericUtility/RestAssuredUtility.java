package com.shopperstack.ecommerce.GenericUtility;

import java.io.IOException;
import java.util.List;

import javax.swing.JList;

import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;

public class RestAssuredUtility {
   public String getDataOnJsonPath(Response res, String jsonpath) {
	List<Object>  list = JsonPath.read(res.asString(), jsonpath);
	return list.get(0).toString();
   }
   
   public boolean verifyDataOnJsonPath(Response res,String jsonpath, String expecteddata) {
	   List<String> list=JsonPath.read(res.asString(),jsonpath);
	   boolean flag=false;
	   for(String sre:list) {
		   if(sre.equals(expecteddata)) {
			   flag=true;
		   }
	   }
	   return flag;
   }
   
   public String getAcessToken() throws IOException {
	   FileUtility flib=new FileUtility();
	   String clientid = flib.getDataFromPropertyFile("ClientID");
	  String clientsecret = flib.getDataFromPropertyFile("Client_Secret");
	Response res= given()
			.formParam("client_id", clientid)
	         .formParam("client_secret", clientsecret)
	         .formParam("grant_type", "client_credentials")
	  .when()
	  .post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
	res.then().log().all();
	String token=res.jsonPath().get("access_token");
	return token;
   }
}

package ShopperProfileTest;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;
import com.shopperstack.ecommerce.pojoUtility.Addresspojo;
import com.shopperstack.ecommerce.pojoUtility.orderpojo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class OrderTest extends APIBaseTest{
@Test(priority = 1)
public void createOrderTest() throws EncryptedDocumentException, IOException {
	String buildingInfo = excel.getDataFromExcelSheet("Address", 1, 0);
	String city = excel.getDataFromExcelSheet("Address", 1, 1);
	String country = excel.getDataFromExcelSheet("Address", 1, 2);
	String landmark = excel.getDataFromExcelSheet("Address", 1, 3);
	String name = excel.getDataFromExcelSheet("Address", 1, 4);
	String phone = excel.getDataFromExcelSheet("Address", 1, 5);
	String pincode = excel.getDataFromExcelSheet("Address", 1, 6);
	String state = excel.getDataFromExcelSheet("Address", 1, 7);
	String streetInfo = excel.getDataFromExcelSheet("Address", 1, 8);
	String type = excel.getDataFromExcelSheet("Address", 1, 9);
	String paymentmode="COD";
	
	String addressid = excel.getDataFromExcelSheet("addressid", excel.getLastRow("addressid"), 0);
	int lastrow = excel.getLastRow("Shopperid");
	String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
	String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
	
	//orderpojo data1=new orderpojo(addressid, buildingInfo, city, country, landmark, name, phone, pincode, state, streetInfo, type, paymentmode);
	String data="{\r\n"
			+ "  \"address\": {\r\n"
			+ "    \"addressId\": "+addressid+",\r\n"
			+ "    \"buildingInfo\": \""+buildingInfo+"\",\r\n"
			+ "    \"city\": \""+city+"\",\r\n"
			+ "    \"country\": \""+country+"\",\r\n"
			+ "    \"landmark\": \""+landmark+"\",\r\n"
			+ "    \"name\": \""+name+"\",\r\n"
			+ "    \"phone\": \""+phone+"\",\r\n"
			+ "    \"pincode\": \""+pincode+"\",\r\n"
			+ "    \"state\": \""+state+"\",\r\n"
			+ "    \"streetInfo\": \""+streetInfo+"\",\r\n"
			+ "    \"type\": \""+type+"\"\r\n"
			+ "  },\r\n"
			+ "  \"paymentMode\": \"COD\"\r\n"
			+ "}";
	Response res = given()
	   .spec(spec)
	   .auth().oauth2(token)
	   .pathParam("shopperID", shopperid)
	   .body(data).log().all()
	.when()
	     .post(ShopperIEndPoints.ADDORDER);
	res.then()
	  .spec(responsespec)
	  .statusCode(201)
	  .log().all();
	String actual=res.jsonPath().getString("message");
	assertEquals("Created", actual);
	System.out.println(addressid);
	String actualid=res.jsonPath().getString("data.orderStatus");
	assertEquals("PLACED", actualid);
}
@Test(priority = 2)
public void getOrderTest() throws EncryptedDocumentException, IOException {
	
	int lastrow = excel.getLastRow("Shopperid");
	String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
	String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
	Response res = given()
			   .spec(spec)
			   .auth().oauth2(token)
			   .pathParam("shopperID", shopperid)
			   
			.when()
			     .get(ShopperIEndPoints.GETORDER);
			res.then()
			   .spec(responsespec)
			   .statusCode(200)
			  .log().all();
			
			String actual=res.jsonPath().getString("message");
			assertEquals("Success", actual);
			String actualid=res.jsonPath().getString("data.orderStatus");
			assertEquals("[PLACED]", actualid);
			
			String orderid = res.jsonPath().getString("data.orderId");
			String orderID=orderid.substring(1, orderid.length()-1);
			excel.setDataInToExcelSheet("orderid", excel.getLastRow("orderid")+1, 0, orderID);
			
}
@Test(priority = 3)
public void getInvoiceTest() throws EncryptedDocumentException, IOException {
	int lastrow = excel.getLastRow("Shopperid");
	String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
	String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
	String orderID = excel.getDataFromExcelSheet("orderid", excel.getLastRow("orderid"), 0);
	Response res = given()
			    .spec(spec)
			   .auth().oauth2(token)
			   .pathParam("shopperID", shopperid)
			   .pathParam("orderId", orderID)
			   
			.when()
			     .get(ShopperIEndPoints.GETINVOICE);
			res.then()
			  .statusCode(200)
			  .log().all();
}
@Test(priority = 4)
public void updateOrderStatusTest() throws EncryptedDocumentException, IOException {
	int lastrow = excel.getLastRow("Shopperid");
	String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
	String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
	String orderID = excel.getDataFromExcelSheet("orderid", excel.getLastRow("orderid"), 0);
	Response res = given()
			   .spec(spec)
			   .auth().oauth2(token)
			   .pathParam("shopperID", shopperid)
			   .pathParam("orderId", orderID)
			   .queryParam("status", "DELIVERED")
			   
			.when()
			     .patch(ShopperIEndPoints.UPDATEORDERSTATUS);
			res.then()
			  .spec(responsespec)
			  .statusCode(200)
			  .log().all();
			String actual=res.jsonPath().getString("message");
			assertEquals("Success", actual);
			String actualid=res.jsonPath().getString("data.orderStatus");
			assertEquals("DELIVERED", actualid);
			
}

}

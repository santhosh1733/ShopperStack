package ShopperProfileTest;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;
import com.shopperstack.ecommerce.pojoUtility.Addresspojo;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

public class AddressTest extends APIBaseTest {
	@Test(priority = 1)
	public void addAddressTest() throws EncryptedDocumentException, IOException {
		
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
		
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		
		Addresspojo data=new Addresspojo( buildingInfo, city, country, landmark, name, phone, pincode, state, streetInfo, type);
		

		
		Response res = given()
		   .spec(spec)
		   .auth().oauth2(token)
		   .pathParam("shopperID", shopperid)
		   .body(data)
		.when()
		     .post(ShopperIEndPoints.ADDADDRESS);
		res.then()
		  .spec(responsespec)
		  .statusCode(201)
		  .log().all();
		
		String actual=res.jsonPath().getString("message");
		assertEquals("Created", actual);
		
		String id=res.jsonPath().getString("data.addressId");
		excel.setDataInToExcelSheet("addressid", excel.getLastRow("addressid")+1, 0, id);
	}
	
	@Test(priority = 2)
public void getAddressTest() throws EncryptedDocumentException, IOException {

	int lastrow = excel.getLastRow("Shopperid");
	String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
	String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
	String id = excel.getDataFromExcelSheet("addressid", excel.getLastRow("addressid"), 0);

	Response res = given()
	   .spec(spec)
	   .auth().oauth2(token)
	   .pathParam("shopperID", shopperid)
	   .pathParam("addressID", id)
	.when()
	     .get(ShopperIEndPoints.GETADDRESS);
	res.then()
	  .spec(responsespec)
	  .statusCode(200)
	  .log().all();
	
	String actual=res.jsonPath().getString("data.addressId");
	assertEquals(id, actual);
	String actualmsg=res.jsonPath().getString("message");
	assertEquals("Success", actualmsg);
	
}
	@Test(priority = 3)
	public void updateAddressTest() throws EncryptedDocumentException, IOException {
		String buildingInfo = excel.getDataFromExcelSheet("Address", 1, 0);
		String city = excel.getDataFromExcelSheet("Address", 1, 1);
		String country = excel.getDataFromExcelSheet("Address", 1, 2);
		String landmark = excel.getDataFromExcelSheet("Address", 1, 3);
		String name = excel.getDataFromExcelSheet("Address", 1, 4);
		String phone = excel.getDataFromExcelSheet("Address", 1, 5);
		String pincode = excel.getDataFromExcelSheet("Address", 1, 6);
		String state = excel.getDataFromExcelSheet("Address", 1, 7);
		String streetInfo = excel.getDataFromExcelSheet("Address", 1, 8);
		String type = "HOME";
		
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		
		Addresspojo data=new Addresspojo( buildingInfo, city, country, landmark, name, phone, pincode, state, streetInfo, type);
		
		Response res = given()
		   .spec(spec)
		   .auth().oauth2(token)
		   .pathParam("shopperID", shopperid)
		   .body(data)
		.when()
		     .post(ShopperIEndPoints.ADDADDRESS);
		res.then()
		   .spec(responsespec)
		   .statusCode(201)
		  .log().all();
		String actualmsg=res.jsonPath().getString("message");
		assertEquals("Created", actualmsg);
		
	}
}


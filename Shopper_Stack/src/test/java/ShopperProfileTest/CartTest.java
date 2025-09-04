package ShopperProfileTest;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;

import io.restassured.response.Response;

public class CartTest extends APIBaseTest {
	@Test(priority = 1)
	public void createCartTest() throws EncryptedDocumentException, IOException {
	String productId = excel.getDataFromExcelSheet("Sheet1", 1, 0);
	int lastrow = excel.getLastRow("Shopperid");
	String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
	String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
	String productid = excel.getDataFromExcelSheet("Sheet1", 1, 0);
	
	String data="{\r\n"
			+ "  \"productId\": "+productid+",\r\n"
			+ "  \"quantity\": 1\r\n"
			+ "}";
	Response res = given()
	   .spec(spec)
	   .auth().oauth2(token)
	   .pathParam("shopperID", shopperid)
	   .body(data)
	.when()
	     .post(ShopperIEndPoints.ADDPRODUCTTOCART);
	res.then()
	   .spec(responsespec)
	   .statusCode(201)
	  .log().all();
	
	String actual=res.jsonPath().getString("message");
	assertEquals("Created", actual);
	String id=res.jsonPath().getString("data.productId");
	String actualid=id.substring(1, id.length()-1);
	assertEquals(actualid, productId);
	}

	
	@Test(priority = 2)
	public void getCartTest() throws EncryptedDocumentException, IOException {
		
			int lastrow = excel.getLastRow("Shopperid");
			String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
			String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
			String productId = excel.getDataFromExcelSheet("Sheet1", 1, 0);

			
			Response res = given()
			   .spec(spec)
			   .auth().oauth2(token)
			   .pathParam("shopperID", shopperid)
			.when()
			     .get(ShopperIEndPoints.GETCART);
			res.then()
			   .spec(responsespec)
			   .statusCode(200)
			  .log().all();
			
			String actual=res.jsonPath().getString("message");
			assertEquals("Success", actual);
			String id=res.jsonPath().getString("data.productId");
			String actualid=id.substring(1, id.length()-1);
			assertEquals(actualid, productId);
			
			
			String itemid = res.jsonPath().getString("data.itemId");
			String data = itemid.substring(1, itemid.length()-1);
			System.out.println(data);
			int lastrow1 = excel.getLastRow("item");
			excel.setDataInToExcelSheet("item", lastrow1+1, 0, data);
			
	}
	@Test(priority = 3)
	public void updateCartTest() throws EncryptedDocumentException, IOException {
		String productId = excel.getDataFromExcelSheet("Sheet1", 1, 0);
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		int lastrow1 = excel.getLastRow("item");
		String itemid = excel.getDataFromExcelSheet("item", lastrow1, 0);

		String data="{\r\n"
				+ "  \"productId\": 27,\r\n"
				+ "  \"quantity\": 3\r\n"
				+ "}";
		Response res = given()
		   .spec(spec)
		   .auth().oauth2(token)
		   .pathParam("shopperID", shopperid)
		   .pathParam("itemID", itemid)
		   .body(data)
		.when()
		     .put(ShopperIEndPoints.UPDATECART);
		res.then()
		   .spec(responsespec)
		   .statusCode(200)
		  .log().all();
		
		String actual=res.jsonPath().getString("message");
		assertEquals("Data Updated", actual);
		String actualid=res.jsonPath().getString("data.productId");
		assertEquals(actualid, productId);
	}
}

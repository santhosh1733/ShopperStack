package ShopperProfileTest;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

public class WishListTest extends APIBaseTest {
	@Test(priority = 1)
	public void addWishListTest() throws EncryptedDocumentException, IOException {
	
		String productId = excel.getDataFromExcelSheet("Sheet1", 1, 0);
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		String productid = excel.getDataFromExcelSheet("Sheet1", 1, 0);
	
		String data="{\r\n"
				+ "  \"productId\": "+productid+",\r\n"
				+ "  \"quantity\": 0\r\n"
				+ "}";
		Response res = given()
		   .spec(spec)
		   .auth().oauth2(token)
		   .pathParam("shopperID", shopperid)
		   .body(data)
		.when()
		     .post(ShopperIEndPoints.ADDPRODUCTTOWISHLIST);
		res.then()
		  .spec(responsespec)
		  .statusCode(201)
		  .log().all();
		
		String actual=res.jsonPath().getString("message");
		assertEquals("Created", actual);
		
	}
	@Test(priority = 2)
	public void getWishListTest() throws EncryptedDocumentException, IOException {
			
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);

		
		given()
		   .spec(spec)
		   .auth().oauth2(token)
		   .pathParam("shopperID", shopperid)
		   
		.when()
		     .get(ShopperIEndPoints.GETWISHLIST)
		.then()
		   .spec(responsespec)
		   .statusCode(200)
		  .log().all();
		
		}
	@Test(priority = 3)
public void deleteWishListTest() throws EncryptedDocumentException, IOException {
		
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		String productid = excel.getDataFromExcelSheet("Sheet1", 1, 0);
		

		given()
		   .spec(spec)
		   .auth().oauth2(token)
		   .pathParam("shopperID", shopperid)
		   .pathParam("productID", productid)
		  
		.when()
		     .delete(ShopperIEndPoints.DELETEPRODUCTFROMWISHLIST)
		.then()
		  .spec(responsespec)
		  .statusCode(204)
		  .log().all();
		
	}

}

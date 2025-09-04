package ShopperProfileTest;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;

import io.restassured.response.Response;

public class ReviewTest extends APIBaseTest{
	@Test(priority = 1)
public void createReviewTest() throws EncryptedDocumentException, IOException {
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		String productid = excel.getDataFromExcelSheet("Sheet1", 1, 0);
		
		String data="{\r\n"
				+ "  \"dateTime\": \"2025-09-01T17:41:50.502Z\",\r\n"
				+ "  \"description\": \"Good product\",\r\n"
				+ "  \"heading\": \"string\",\r\n"
				+ "  \"rating\": 3,\r\n"
				+ "  \"shopperId\": "+shopperid+",\r\n"
				+ "  \"shopperName\": \"jack\"\r\n"
				+ "}";
		Response res = given()
				   .spec(spec)
				   .auth().oauth2(token)
				   .queryParam("productId",productid)
				   .body(data)
				   
				.when()
				     .post(ShopperIEndPoints.GIVEREVIEW);
				res.then()
				  .spec(responsespec)
				  .statusCode(200)
				  .log().all();
				
				String actual=res.jsonPath().getString("message");
				assertEquals("Success", actual);
				
				String reviewid = res.jsonPath().getString("data.reviewId");
				String reviewID=reviewid.substring(1, reviewid.length()-1);
				excel.setDataInToExcelSheet("reviewid", excel.getLastRow("reviewid")+1, 0, reviewID);
}
	@Test(priority = 2)
	public void getREviewTest() throws EncryptedDocumentException, IOException {
		int lastrow = excel.getLastRow("Shopperid");
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		
		Response res = given()
				   .spec(spec)
				   .auth().oauth2(token)
				   .pathParam("productId", 27)
				   
				.when()
				     .get(ShopperIEndPoints.GETREVIEW);
				res.then()
				  .spec(responsespec)
				  .statusCode(200)
				  .log().all();
				
				String actual=res.jsonPath().getString("message");
				assertEquals("Success", actual);
		
	}
	@Test(priority = 3)
	public void updateReviwTest() throws EncryptedDocumentException, IOException {
		
		int lastrow = excel.getLastRow("Shopperid");
		String shopperid = excel.getDataFromExcelSheet("Shopperid", lastrow, 0);
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		String reviewID = excel.getDataFromExcelSheet("reviewid", excel.getLastRow("reviewid"), 0);
		String productid = excel.getDataFromExcelSheet("Sheet1", 1, 0);
		
		String data="{\r\n"
				+ "  \"description\": \"bad product\",\r\n"
				+ "  \"heading\": \"string\",\r\n"
				+ "  \"rating\": 3,\r\n"
				+ "  \"shopperId\": "+shopperid+",\r\n"
				+ "  \"shopperName\": \"jack\"\r\n"
				+ "}";
		Response res = given()
				   .spec(spec)
				   .auth().oauth2(token)
				   .pathParam("reviewId", reviewID)
				   .queryParam("productId", productid)
				   .body(data)
				   
				.when()
				     .put(ShopperIEndPoints.UPDATEREVIEW);
				res.then()
				  .spec(responsespec)
				  .statusCode(200)
				  .log().all();
				
				String actual=res.jsonPath().getString("message");
				assertEquals("Success", actual);
	}
}

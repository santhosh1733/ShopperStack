package ShopperProfileTest;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;

import io.restassured.response.Response;

public class DeleteTest extends APIBaseTest{
	@Test(priority = 1)
	public void deleteAddressTest() throws EncryptedDocumentException, IOException {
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
				     .delete(ShopperIEndPoints.DELETEADDRESS);
				res.then()
				  .spec(responsespec)
				  .statusCode(204)
				  .log().all();
	}
	@Test(priority = 2)
	public void deleteReviewTest() throws EncryptedDocumentException, IOException {
		int lastrow = excel.getLastRow("Shopperid");
		String token = excel.getDataFromExcelSheet("Shopperid", lastrow, 1);
		String reviewID = excel.getDataFromExcelSheet("reviewid", excel.getLastRow("reviewid"), 0);
		
		
		Response res = given()
				   .spec(spec)
				   .auth().oauth2(token)
				   .pathParam("reviewId",reviewID )
				   .queryParam("productId", 27)
				   
				.when()
				     .delete(ShopperIEndPoints.DELETEREVIEW);
				res.then()
				  .spec(responsespec)
				  .statusCode(404)
				  .log().all();
	}
}

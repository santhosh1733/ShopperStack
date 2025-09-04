package ShopperProfileTest;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class ViewAllTheProductTest extends APIBaseTest{
@Test
	public void viewProductTest() throws EncryptedDocumentException, IOException {
	
		Response res = given()
		   .spec(spec)
	    .when()
		    .get(ShopperIEndPoints.VIEWPRODUCT);
		res.then()
		   .spec(responsespec)
		   .statusCode(200)
		   .log().all();
		String productid = res.jsonPath().getString("data[1].productId");
	
		
	}
}

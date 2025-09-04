package ShopperProfileTest;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;

import io.restassured.response.Response;

public class LoginTest extends APIBaseTest{
	@Test
	public void loginTest() throws EncryptedDocumentException, IOException {
		int lastrow = excel.getLastRow("ShopperStack");
		String email = excel.getDataFromExcelSheet("ShopperStack", lastrow, 0);
		String password = excel.getDataFromExcelSheet("ShopperStack", lastrow, 1);
		
		String data="{\r\n"
				+ "  \"email\": \""+email+"\",\r\n"
				+ "  \"password\": \""+password+"\",\r\n"
				+ "  \"role\": \"SHOPPER\"\r\n"
				+ "}";
		
		Response res = given()
		   .spec(spec)
		   .body(data)
		.when()
		    .post(ShopperIEndPoints.LOGIN);
		res.then()
		    .spec(responsespec)
		    .statusCode(200)
		   .log().all();
		
		String resemail=res.jsonPath().getString("data.email");
		assertEquals(email, resemail);
		
		String userid = res.jsonPath().getString("data.userId");
		int lastrow1 = excel.getLastRow("Shopperid");
		
		excel.setDataInToExcelSheet("Shopperid", lastrow1+1, 0, userid);
		String token = res.jsonPath().getString("data.jwtToken");
		excel.setDataInToExcelSheet("Shopperid", lastrow1+1, 1, token);
	}

}

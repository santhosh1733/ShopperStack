package ShopperProfileTest;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.shopperstack.ecommerce.ApibaseTest.APIBaseTest;
import com.shopperstack.ecommerce.GenericUtility.JavaUtility;
import com.shopperstack.ecommerce.IEndpoint.ShopperIEndPoints;
import com.shopperstack.ecommerce.pojoUtility.Registershopper;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

public class RegisterShopperTset extends APIBaseTest{
	public String email;
	public String password;
	@Test
public void registerTest() throws EncryptedDocumentException, IOException {
		
		int random=java.getRandomNumber();
		email="santhosh"+random+"@gmail.com";
		password="S@nthosh"+random;
		int lastrow = excel.getLastRow("ShopperStack");
		excel.setDataInToExcelSheet("ShopperStack", lastrow+1, 0, email);
		excel.setDataInToExcelSheet("ShopperStack", lastrow+1, 1, password);

		Registershopper obj=new Registershopper("bangalore", "india",email, "santhosh", "MALE", "n", password, "9876543210", "karnataka");
		
	Response res = given()
	     .queryParam("zoneId", "ALPHA")
	     .spec(spec)
	    .body(obj)
	.when()
	      .post("https://www.shoppersstack.com/shopping/shoppers");
	res.then()
	  .spec(responsespec)
	  .statusCode(201)
	  .log().all();
	
	String resemail=res.jsonPath().getString("data.email");
	assertEquals(email, resemail);
}
}

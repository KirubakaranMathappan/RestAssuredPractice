package test.chaining;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class Getuser {
		
	@Test(priority=2)
	public void test_Getuser(ITestContext context) {
		
		//int id = (int) context.getAttribute("user_id");
		int id = (int) context.getSuite().getAttribute("user_id");

		
		String bearerToken="4a26adbb0fc6e6a1dd95b4095bc97c6d8b6fdfddde1fbd4f7e4960c1f7b9e853";

		given()
			.headers("Authorization","Bearer "+bearerToken)
			.pathParam("id", id)
		
		
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}")
		
		.then()
			.statusCode(200)
			.log().all();
			
		
			
	}
	

}

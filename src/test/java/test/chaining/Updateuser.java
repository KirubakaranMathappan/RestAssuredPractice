package test.chaining;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class Updateuser {
		
	@Test(priority=3,groups="smoke")
	public void test_updateUser(ITestContext context) {
		
		//int id = (int) context.getAttribute("user_id");
		int id = (int) context.getSuite().getAttribute("user_id");

		Faker f=new Faker();
		JSONObject data=new JSONObject();
		
		data.put("name", f.name().username());
		data.put("email", f.internet().emailAddress());
		data.put("gender", "male");
		data.put("status", "active");
		
		String bearerToken="4a26adbb0fc6e6a1dd95b4095bc97c6d8b6fdfddde1fbd4f7e4960c1f7b9e853";

		given()
			.headers("Authorization","Bearer "+bearerToken)
			.contentType("application/json")
			.body(data.toString())
			.pathParam("id", id)
			
		.when()
			.put("https://gorest.co.in/public/v2/users/{id}")
		
		.then()
		.statusCode(200)
		.log().all();
	}
}

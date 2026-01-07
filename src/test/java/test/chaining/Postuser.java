package test.chaining;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
public class Postuser {
	

	
	@Test(priority=1)
	public void createUser(ITestContext context) {
		
		Faker f=new Faker();
		
		JSONObject data=new JSONObject();
		
		data.put("name", f.name().fullName());
		data.put("email", f.internet().emailAddress());
		data.put("gender", "Male");
		data.put("status","inactive");
		
		String bearerToken="4a26adbb0fc6e6a1dd95b4095bc97c6d8b6fdfddde1fbd4f7e4960c1f7b9e853";
			
		int id = 
				given()
				.headers("Authorization","Bearer "+bearerToken)
				.contentType("application/json")
				.body(data.toString())
			
			.when()
				.post("https://gorest.co.in/public/v2/users")
				.jsonPath().getInt("id");
			
	//	context.setAttribute("user_id", id);		//in this method id access only with in the test in testng.xml
													// if we user different tests in xml it wont work	
	
		context.getSuite().setAttribute("user_id", id);	// this is suit level method so it will access across xml
			
		}
			
	

}

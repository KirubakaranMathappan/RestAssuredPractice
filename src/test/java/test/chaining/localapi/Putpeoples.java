package test.chaining.localapi;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

public class Putpeoples {
	
	@Test
	public void test_put(ITestContext context) {
		
		String id = (String) context.getSuite().getAttribute("user_id") ;
		
		Faker fak=new Faker();
		JSONObject data=new JSONObject();
		
		data.put("firstName", fak.name().firstName());
		data.put("lastName", fak.name().lastName());
		data.put("gender", "male");
		data.put("age",31);
		data.put("number", fak.phoneNumber().cellPhone());
		String[] address= {fak.address().streetName(), fak.address().cityName()};
		data.put("address",address);
		
			given()
				.contentType("application/json")
				.body(data.toString())
				.pathParam("id", id)
			
			.when()
				.put("http://localhost:3000/people/{id}")
				
			.then()
			.statusCode(200)
			.log().all();

	}

}

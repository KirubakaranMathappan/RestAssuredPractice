package test.chaining.localapi;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import io.restassured.response.Response;

@Test
public class Postpeoples {
	
	
	@Test	
	public void test_post(ITestContext context) {
		
		
		Faker fak=new Faker();
		JSONObject data=new JSONObject();
		
		data.put("firstName", fak.name().firstName());
		data.put("lastName", fak.name().lastName());
		data.put("gender", "male");
		data.put("age",29);
		data.put("number", fak.phoneNumber().cellPhone());
		String[] address= {fak.address().streetName(), fak.address().cityName()};
		data.put("address",address);
		
	Response res=
			given()
				.contentType("application/json")
				.body(data.toString())
					
			.when()
				.post("http://localhost:3000/people");
	
			Assert.assertEquals(res.getStatusCode(), 201);
			
			String id = res.jsonPath().getString("id");
			System.out.println(id);
			
			context.getSuite().setAttribute("user_id", id);
			
	
	}


}

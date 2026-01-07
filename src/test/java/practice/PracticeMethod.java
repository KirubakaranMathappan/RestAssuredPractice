package practice;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.HashMap;
import org.testng.annotations.Test;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class PracticeMethod {
		
	@Test(priority=2)
	 void updateData() {
		 HashMap<String, Object> data=new HashMap<>();   
				data.put("id", "4");
				data.put("firstName","Kiruba");
				data.put("lastName", "karan");
				data.put("gender", "male");
				data.put("age", "30");
				data.put("number", "9652178910");
				
				String addressArr[] = {"Tnagar","Chennai"};
				data.put("address",addressArr);

				 given()
					.contentType("application/json")
					.body(data)				
		 
				.when()
					.put("http://localhost:3000/people/4")
				 				 
				.then()
				.statusCode(200)
				.body("age", equalTo("30"))
				.body("address[0]", equalTo("Tnagar"))
				.log().all();
		}
	
		@Test(priority=1)
		void getFile() {
			
			given()

			.when()
				.get("http://localhost:3000/people/4")
			
			.then()
			.statusCode(200)
			.log().all();
			

	}
	
	
	
	
	

}

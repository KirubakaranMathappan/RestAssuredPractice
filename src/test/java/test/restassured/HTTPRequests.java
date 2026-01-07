package test.restassured;

import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;


public class HTTPRequests {
		
	int id;
	
		@Test(priority=1)
		void getUser() {
		
		given()
			.header("x-api-key", "reqres_68beaaeb1c7e4a20ac438eba18e5b036")
			
		.when()
			.get("https://reqres.in/api/users?page=2")
		
		.then()
			.statusCode(200)
			.body("page",equalTo(2))   // from response body page field verification
			.log().all();	
			
		}
	

	
	@Test(priority=2)
	void postuser() {
				
		HashMap<String, String> data=new HashMap<String, String>();
		
		data.put("name", "Karan");
		data.put("job", "leader");
		
		
		id=given()
			.header("x-api-key", "reqres_68beaaeb1c7e4a20ac438eba18e5b036")
			.contentType("application/json")
			.body(data)
		
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");     // from response get there is id available so get id to use chaining purpose
										// getInt is used to get integer value, if name or job means use getString 
			
//		.then()							// in this post method we are not validating so then no need.
//			.statusCode(201)
//			.log().all();
	}
	
	
	
	@Test(priority=3, dependsOnMethods= {"postuser"})
	void updateUser() {
		HashMap<String, String> data=new HashMap<String, String>();
		data.put("name","Karan");
		data.put("job","Tester");
		
		
		given()
			.header("x-api-key", "reqres_68beaaeb1c7e4a20ac438eba18e5b036")
			.contentType("application/json")
			.body(data)
		
		.when()
			.put("https://reqres.in/api/users/"+id)
			
		.then()
			.statusCode(200)
			.log().all();
		
		}
	
	
	@Test(priority=4)
	void deleteUser(){
		
		given()
		.header("x-api-key", "reqres_68beaaeb1c7e4a20ac438eba18e5b036")
		
		.when()
			.delete("https://reqres.in/api/users/"+id)
		
		.then()
			.statusCode(204)
			.log().all();
			
		
		
	}

	
	

}

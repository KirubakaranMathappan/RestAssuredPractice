package test.pathandqueryparameter;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.sql.DatabaseMetaData;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class PathandQueryparameter {
	
	@Test(priority=1)
	public void pathparameterandQuerypara() {
		
		//https://reqres.in/api/users?page=2&id=8
		
		given()
		.header("x-api-key", "reqres_68beaaeb1c7e4a20ac438eba18e5b036")
		.pathParam("mypath","users")
		.queryParam("page", "2")
		.queryParam("id","8")
		
		.when()
			.get("https://reqres.in/api/{mypath}")  // in url no need to use quer parameter only have to assign path parameter
		
		.then()
		.statusCode(200)
		.body("data.id",equalTo(8))						// to check the response in json body give body heading.key 
		.body("data.first_name",equalTo("Lindsay"))    // if the value need to verify overall in the json we can give direct 
		.body("support.text",equalTo("Tired of writing endless social media content? Let Content Caddy generate it for you."))
		.log().all();
		
	}
	
	@Test(priority=2)
	public void pathparameterandQueryparavalidation() {
		
		// https://reqres.in/api/users?page=2
		given()
			.header("x-api-key", "reqres_68beaaeb1c7e4a20ac438eba18e5b036")
			.pathParam("mypath", "users")
			.queryParam("page", "2")
		
		.when()
			.get("https://reqres.in/api/{mypath}")
		
		
		.then()
		.statusCode(200)
		.header("content-type","application/json; charset=utf-8")
		.body("page", equalTo(2))
		.body("per_page", equalTo(6))
		.body("data.id[1]", equalTo(8))		
		.body("data[5].first_name", equalTo("Rachel"));
		
		
		
		
	}
	
	

}

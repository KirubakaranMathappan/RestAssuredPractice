package test.diffwaysdatamethods;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.nio.file.Path;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

/*
1.Hashmap
2.org.json
3.POJO
4.external json
 */

public class DiffwaystoCreatePostRequestbody {
	
//1.HashMap 
	//@Test(priority=1)
	 void testPostUsingHashMap() {
		 
		 HashMap<String, Object> data=new HashMap<>();   // inside generaic key as string and value is Object
														//   object means we can store any data types			
		 data.put("id", "4");
		 data.put("firstName","Kiruba");
		 data.put("lastName", "karan");
		 data.put("gender", "male");
		 data.put("age", "29");
		 data.put("number", "9652178910");
		 
		 String addressArr[] = {"Mambalam","Chennai"};
		 data.put("address",addressArr);
				 
		 given()	
		 	.contentType("application/json")
		 	.body(data)
		 
		 .when()
		 	.post("http://localhost:3000/people")
		 
		 .then()
		 .statusCode(201)
		 .body("firstName",equalTo("Kiruba"))
		 .body("age",equalTo("29"))
		 .body("address[0]",equalTo("Mambalam"))
		 .body("address[1]",equalTo("Chennai"))
		 .header("Content-type","application/json")
		 .log().all();
	 }
	
	//@Test(priority=2)
	void testdeleteUsingHashMap() {
		
		given()
		
		.when()
			.delete("http://localhost:3000/people/4")
		
		.then()
		.statusCode(200);
		
	}
	
	
//	Org.Json method   -----------> its same as Hashmap type only json object need to create instead of Hashmap
	
	//@Test(priority=1)
	 void testPostUsingOrgJson() {             
		
		JSONObject data=new JSONObject();
		
			data.put("id", "4");
			data.put("firstName","Kiruba");
			data.put("lastName", "karan");
			data.put("gender", "male");
			data.put("age", "30");
			data.put("number", "9652178910");
			
			String addressArr[] = {"Mambalam","Chennai"};
			data.put("address",addressArr);
			
			given()	
			.contentType("application/json")
			.body(data.toString())							// in org.json method need to give data.toString()
			
			.when()
			.post("http://localhost:3000/people")
			
			.then()
			.statusCode(201)
			.body("firstName",equalTo("Kiruba"))
			.body("age",equalTo("30"))
			.body("address[0]",equalTo("Mambalam"))
			.body("address[1]",equalTo("Chennai"))
			.header("Content-type","application/json")
			.log().all();
			}
			
		//	@Test(priority=2)
			void testdeleteUsingOrgJson() {
			
			given()
			
			.when()
			.delete("http://localhost:3000/people/4")
			
			.then()
			.statusCode(200);
			
			}
			
			
// POJO method
	//	@Test(priority=1)	
	void testPostUsingPOJO() {
			
			POJOdata data=new POJOdata();
			
			data.setId("4");
			data.setFirstName("Kiruba");
			data.setLastName("karan");
			data.setGender("Male");
			data.setAge(30);
			data.setNumber("9871254093");
			String[] addressarr= {"Tnagar","Chennai"};
			data.setAddress(addressarr);
		
			given()	
			.contentType("application/json")
			.body(data)							
			
			.when()
			.post("http://localhost:3000/people")
			
			.then()
			.statusCode(201)
			.body("firstName",equalTo("Kiruba"))
			.body("age",equalTo(30))
			.body("address[0]",equalTo("Tnagar"))
			.body("address[1]",equalTo("Chennai"))
			.header("Content-type","application/json")
			.log().all();
			}
		
		
	//	@Test(priority=2)
				void testdeleteUsingPOJO() {
				
				given()
				
				.when()
				.delete("http://localhost:3000/people/4")
				
				.then()
				.statusCode(200);
			}	
		
				
// External JSON data				
	@Test(priority=1)		
	void testPostUsingExternalJson() throws FileNotFoundException {
		
		File f=new File(System.getProperty("user.dir")+"\\RestAssured\\src\\test\\resources\\data.json");
		FileReader fr=new FileReader(f);
		JSONTokener jt=new JSONTokener(fr);
		JSONObject data=new JSONObject(jt);
		
		given()	
		.contentType("application/json")
		.body(data.toString())							
		
		.when()
		.post("http://localhost:3000/people")
		
		.then()
		.statusCode(201)
		.body("firstName",equalTo("Kiruba"))
		.body("age",equalTo(31))
		.body("address[0]",equalTo("Chepak"))
		.body("address[1]",equalTo("Chennai"))
		.header("Content-type","application/json")
		.log().all();
	}
	
	//@Test(priority=2)
	void testdeleteUsingExternalJson() {
	
			given()
			
			.when()
			.delete("http://localhost:3000/people/4")
			
			.then()
			.statusCode(200);
}	
				
}

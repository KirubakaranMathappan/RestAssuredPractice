package test.parse;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.net.http.HttpResponse.BodyHandler;
import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class ParsingJSON {
	
//	@Test (priority=1)
	public void parseJSONResponse1() {
	//Approach 1 ----> verify the response by then section	
		
		given()
			
		.when()
			.get("http://localhost:3000/students")
		
		.then()
		.statusCode(200)
		.header("Content-Type",equalTo("application/json"))
		.body("id[0]", equalTo("1"))	
		.body("Courses[0][1]",equalTo("Selenium"))
		.log().body();
		}
	
	//@Test(priority=2)
	public void parseJSONResponse2() {
		//Approach 2 ----> verify the response by response variable method	
		
	Response res = 
				given()
				
				.when()
					.get("http://localhost:3000/students");
	
		String cour = res.body().jsonPath().get("Courses[0][1]").toString();
		Assert.assertEquals(cour, "Selenium");
		Assert.assertEquals(res.getStatusCode(),200);
		Assert.assertEquals(res.header("Content-Type"),"application/json");
		String course = res.jsonPath().get("Courses[0][1]").toString();
		Assert.assertEquals(course, "Selenium");
		String id = res.jsonPath().get("id[0]").toString();
		Assert.assertEquals(id,"1");	 
	}
	
	//@Test(priority=3)
	public void parseJSONResponse3() {
		
		Response res = 
				given()
				
				.when()
					.get("http://localhost:3000/students");

		JSONArray ja=new JSONArray(res.asString());
		
//		JSONObject jo=new JSONObject(res.asString());
//		for(int i=0;i<jo.getJSONArray("").length();i++) {
//			String student_names = jo.getJSONArray("").getJSONObject(i).get("Name").toString();
//			System.out.println(student_names);
//		}
		
		boolean cour_status=false;
		
		for(int k=0;k<ja.length();k++) {			
			 JSONArray jsonArray = ja.getJSONObject(k).getJSONArray("Courses");
			 
			 	for(Object cour:jsonArray) {
			 		if(cour.equals("Selenium")) {
			 			cour_status=true;
			 			break;
			 		}
			 }
		}
		Assert.assertEquals(cour_status, true);
		
		boolean std_name=false;
		for(int i=0;i<ja.length();i++) {
			String names = ja.getJSONObject(i).get("Name").toString();
			if(names.equalsIgnoreCase("karan")) {
				std_name=true;
				break;
			}
		}
		Assert.assertEquals(std_name, true);
	}
	
	
	@Test(priority=4)
	public void parseJSONResponse4() {
		
		Response res = given()
		
		.when()
			.get("http://localhost:3000/0");
		
		Assert.assertEquals(res.getStatusCode(),200);
		Assert.assertEquals(res.contentType(), "application/json");
		JSONObject jo=new JSONObject(res.asString());
		
		boolean id_status=false;
		for(int i=0;i<jo.getJSONArray("users").length();i++) {
			String users = jo.getJSONArray("users").getJSONObject(i).get("id").toString();
			if(users.equals("1")) {
				id_status=true;
				break;
			}
		}
		Assert.assertEquals(id_status, true);	
		}

}

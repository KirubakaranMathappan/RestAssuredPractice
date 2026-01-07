package test.cookiesandheaders;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;

public class Headerss {
	
	@Test(priority=1)
	private void headersvalidation() {

		given()
		
		.when()
			.get("https://www.google.com/")
			
		.then()
		.header("content-type","text/html; charset=ISO-8859-1")
		.header("server", "gws")
		.header("content-encoding","gzip")
		.log().cookies()
		.log().headers()
		.log().body();
		
		
	}
	
	@Test(priority=2)
	public void headersfromresponse() {
		
		Response res=given()
		
		.when()
			.get("https://www.google.com/");
		
			Headers headers = res.getHeaders();
			
			for(Header hd:headers) {
			System.out.println(hd.getName() +"  "+hd.getValue());		
			}
			System.out.println(res.getTime());
			Assert.assertTrue(res.time()<2000);
	}
	
	
	
	
	

}

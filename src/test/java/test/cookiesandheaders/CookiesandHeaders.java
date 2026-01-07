package test.cookiesandheaders;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class CookiesandHeaders {
	
	//@Test(priority=1)
	public void validationofCookies() {
		
		given()
		
		.when()
			.get("https://www.google.com/")
			
		.then()
		.statusCode(200)
		.cookie("AEC","AaJma5snlU5eMbGExJbzRdnD24qMO1V9jgfvk4wCit2YUMFMrXZ39CgNxZE") // cookie will change every response so we cannot directly validate
		.log().all();
	}
	
	
	@Test(priority=2)
	public void validationofsingleCookie() {
		
		Response res=given()
		
		.when()
		 	.get("https://www.google.com/");
		
		String single_cookie = res.getCookie("AEC");	// in this method we now the cookie keyname so we directly get the value
		System.out.println("AEC :" +single_cookie);		
		Assert.assertTrue(!res.getCookies().isEmpty());
	
	}
	
	
	// get mutiple cookies 
	
	@Test(priority=3)
	public void validationofmultipleCookies() {
		
		Response res=given()
				
				.when()
				 	.get("https://www.google.com/");
				
				Map<String, String> all_cookies = res.getCookies();
				System.out.println("Key set   : "+all_cookies.keySet());
				System.out.println("value set : "+all_cookies.values());
				
				for(String key:all_cookies.keySet()) {
					String cookie_value = res.getCookie(key);
					System.out.println(key + " : " +cookie_value);
				}				
	}
		
	
	
	

}

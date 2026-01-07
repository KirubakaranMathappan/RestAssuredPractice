package test.parse;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class ParsingXML {
	
	@Test(priority=1)
	public void testXMLResponse() {
		
		given()
		
		.when()
			.get("https://www.w3schools.com/xml/simple.xml")
		
		.then()
		.statusCode(200)
		.header("content-type","text/xml")
		.body("breakfast_menu.food[0].name", equalTo("Belgian Waffles"));
	}
	
	@Test(priority=2)
	public void testXMLResponse2() {
		
		Response res = given()
		
		.when()
			.get("https://www.w3schools.com/xml/simple.xml");
		
		Assert.assertEquals(res.getStatusCode(),200);
		Assert.assertEquals(res.header("content-type"),"text/xml");
		Assert.assertEquals(res.xmlPath().get("breakfast_menu.food[0].name").toString(),"Belgian Waffles");
	}
	
	@Test(priority=3)
	public void testXMLResponse3() {
		
		Response res = given()
		
		.when()
			.get("https://www.w3schools.com/xml/simple.xml");
		
		XmlPath xmlobj=new XmlPath(res.asString());
				
		List<String> foodlist = xmlobj.getList("breakfast_menu.food");
		System.out.println("Total Food List: "+ foodlist.size());
		Assert.assertEquals(foodlist.size(),5);
		
		List<String> foodnames = xmlobj.getList("breakfast_menu.food.name");
		
		boolean foodname_status=false;
		for (String foodname:foodnames) {
			if(foodname.equals("French Toast")) {
				foodname_status=true;
				break; 
			}
		}
		Assert.assertEquals(foodname_status, true);
	
		List<String> calories = xmlobj.getList("breakfast_menu.food.calories");
		
		for(String cal:calories) {
			System.out.println(cal);			
		}
		
		int sum=0;
		for(int i=0;i<calories.size();i++) {
			String cal = xmlobj.getList("breakfast_menu.food.calories").get(i).toString();
			sum=sum+Integer.parseInt(cal);
		}
		System.out.println("total_calorie : " +sum);	
		Assert.assertEquals(sum,4000);
		
		

	}



}





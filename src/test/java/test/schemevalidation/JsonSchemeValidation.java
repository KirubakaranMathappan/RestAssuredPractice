package test.schemevalidation;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;

public class JsonSchemeValidation {

		@Test
		 void jsonschemaValidation() {
				
			given()
			
			.when()
				.get("http://localhost:3000/people")
			
			
			.then()
			.assertThat().body(JsonSchemaValidator.matchesJsonSchemaInClasspath("peoplessschema.json"));
			
			
		}
	
}

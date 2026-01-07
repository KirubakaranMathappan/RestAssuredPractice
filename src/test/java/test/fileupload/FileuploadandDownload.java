package test.fileupload;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;

import org.testng.annotations.Test;

public class FileuploadandDownload {

	@Test(priority=1)
	public void singleFileUpload() {
		
		File file=new File("D:\\RestAssured\\fileupload\\text1.txt");
		
		given()
			.multiPart("file",file)
			.contentType("multipart/form-data")
		
		.when()
			.post("http://localhost:9090/uploadFile")
		
		.then()
		.statusCode(200)
		.body("fileName", equalTo("text1.txt"))
		.body("size", equalTo(53))
		.time(lessThan(2000L))
		.log().all();	
	}
	
	//@Test(priority=2)
	public void mutiFileUpload() {
		
		File f1=new File("D:\\RestAssured\\fileupload\\text1.txt");
		File f2=new File("D:\\RestAssured\\fileupload\\text2.txt");

		given()
			.multiPart("files",f1)
			.multiPart("files",f2)
			.contentType("multipart/form-data")
		
		.when()
			.post("http://localhost:9090/uploadMultipleFiles")
		
		.then()
		.statusCode(200)
		.body("[0].fileName", equalTo("text1.txt"))
		.body("[1].fileName", equalTo("text2.txt"))
		.log().all();

	}
	
	@Test(priority=2)
	public void fileDownload() {
		
		given()
		
		.when()
			.get("http://localhost:9090/downloadFile/text1.txt")
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	
	
	
	
	
	
	
	
}

package apitestcases;

import static io.restassured.RestAssured.*;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DeleteRequest 
{
	@BeforeTest
	public void baseURI()
	{
		baseURI = "http://localhost:3000";
	}
	
	@Test
	public void deleteData()
	{
		when()
		.delete("/weather/2")
		.then()
		.assertThat()
		.statusCode(200);
	}
}

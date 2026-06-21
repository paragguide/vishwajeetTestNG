package apitestcases;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GetRequest 
{
	
	@BeforeTest
	public void baseURI()
	{
		baseURI = "http://localhost:3000";
	}
	
	@Test
	public void test()
	{
		given()
		.queryParam("id", 1)
		.when()
		.get("/city")
		.then()
		.assertThat()
		.statusCode(200)
		.log().all()
		.body("[0].name", equalTo("delhi"));
		
		
	}

}

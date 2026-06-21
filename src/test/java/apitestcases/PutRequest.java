package apitestcases;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

import org.json.simple.JSONObject;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PutRequest 
{
	@BeforeTest
	public void baseURI()
	{
		baseURI = "http://localhost:3000";
	}
	
	@Test
	public void putdata()
	{
		// update in weather..
		JSONObject ob = new JSONObject();
		//ob.put("date", "03-02-2025");
		ob.put("condition", "Pollution");
		
		given()
		.header("Content-Type","application/json")
		.body(ob.toJSONString())
		.when()
	//	.put("/weather/2")
		.patch("/weather/2")
		.then()
		.log().all()
		.assertThat()
		.statusCode(200)
		.body("condition", equalTo("Light Cold"));
	}

}

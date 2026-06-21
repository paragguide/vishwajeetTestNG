package apitestcases;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;

import org.json.simple.JSONObject;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class PostRequest 
{
	@BeforeTest
	public void baseURI()
	{
		baseURI = "http://localhost:3000";
	}
	
	@Test
	public void postdata()
	{
		// post in city
		JSONObject ob = new JSONObject();
		ob.put("name", "New York");
		
		String resbody = given()
		.header("Content-Type","application/json")
		.body(ob.toJSONString())
		.when()
		.post("/city")
		.then()
		.log().all()
		.assertThat()
		.statusCode(201)
		.extract()
		.body()
		.asString();
		
		JsonPath js = new JsonPath(resbody); // used to get some data from response
		String newid = js.getString("id"); // json path finder
		
		// post in weather 
		JSONObject ob2 = new JSONObject();
		ob2.put("id", newid);
		ob2.put("condition", "Storm");
		ob2.put("date", "03-02-2025");
		
		given()
		.header("Content-Type","application/json")
		.body(ob2.toJSONString())
		.when()
		.post("/weather")
		.then()
		.log().all()
		.assertThat()
		.statusCode(201);
		
	
	}
}

package resources;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIUtils {

	private static final String Base_Url = ConfigReader.get("base_URL");
	private static final String TOKEN = ConfigReader.get("bearer_Token");
	private static final String CONTENT_TYPE = ConfigReader.get("content-Type");

	static Response res;
	
	// Common method to get request
	public static RequestSpecification getRequest() {
		return given().baseUri(Base_Url).header("Authorization", TOKEN);
	}

	// Common method to post request
		public static RequestSpecification postRequest() {
			return getRequest().contentType(CONTENT_TYPE);
		}
		
		

		
		
//public static classname responsebody() {
//	return new 
//}
}

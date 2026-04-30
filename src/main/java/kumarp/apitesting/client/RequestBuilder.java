package kumarp.apitesting.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import kumarp.apitesting.config.ConfigManager;
import kumarp.apitesting.filters.LoggingFilter;

public class RequestBuilder {
   
	
	public static RequestSpecification getRequestSpec() {
		String baseUrl = ConfigManager.getInstance().get("base.url");

        return RestAssured
                .given()
                .filter(new LoggingFilter())
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
//                .log().all();
	}
		
	
	
	
}


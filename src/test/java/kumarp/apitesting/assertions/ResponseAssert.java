package kumarp.apitesting.assertions;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseAssert {

    private Response response;

    private ResponseAssert(Response response) {
        this.response = response;
    }

    public static ResponseAssert assertThat(Response response) {
        return new ResponseAssert(response);
    }

    public ResponseAssert hasStatus(int expectedStatus) {
        Assert.assertEquals(response.getStatusCode(), expectedStatus,
                "Expected status " + expectedStatus + " but found " + response.getStatusCode());
        return this;
    }

    public ResponseAssert hasJsonField(String key, String expectedValue) {
        String actual = response.jsonPath().getString(key);
        Assert.assertEquals(actual, expectedValue,
                "Mismatch for key: " + key);
        return this;
    }
    
    public ResponseAssert hasSchemaMatch(String schemaPath) {
    	response.then().assertThat()
        .body(matchesJsonSchemaInClasspath(schemaPath));
return this;
        

    }
}
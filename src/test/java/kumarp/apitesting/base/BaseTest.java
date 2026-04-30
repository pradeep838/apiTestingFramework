package kumarp.apitesting.base;




import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    @BeforeSuite
    public void setup() {
        // You can initialize global things here
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        System.out.println("===== Test Execution Started =====");
    }
}
package kumarp.apitesting.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import kumarp.apitesting.assertions.ResponseAssert;
import kumarp.apitesting.base.BaseTest;
import kumarp.apitesting.models.UserRequest;
import kumarp.apitesting.services.UserService;

@Epic("User API")
@Feature("User Management")
public class UserTest extends BaseTest {

	@Test
	@Story("Create User")
	@Severity(SeverityLevel.CRITICAL)
	public void createUserTest() {

		UserService userService = new UserService();
		UserRequest user = new UserRequest();
		user.setName("Pradeep");
		Response response = userService.createUser(user);
		Assert.assertEquals(response.getStatusCode(), 201);

		ResponseAssert.assertThat(response).hasStatus(201).hasJsonField("name", "Pradeep")
		.hasSchemaMatch("schemas/createUserSchema.json");
	}

	@Test
	@Story("Create User")
	@Severity(SeverityLevel.CRITICAL)
	public void createUserTest2() {

	}
}
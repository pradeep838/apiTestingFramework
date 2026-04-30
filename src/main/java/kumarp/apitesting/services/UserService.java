package kumarp.apitesting.services;



import io.restassured.response.Response;
import kumarp.apitesting.constants.Endpoints;
import kumarp.apitesting.enums.HttpMethod;
public class UserService extends BaseService {

    public Response createUser(Object requestBody) {
        return apiClient.sendRequest(
                HttpMethod.POST,
                Endpoints.BASE_USERS,
                requestBody,
                defaultHeaders,
                null
        );
    }

    public Response getUserById(String userId) {
        String endpoint = Endpoints.USER_BY_ID.replace("{id}", userId);

        return apiClient.sendRequest(
                HttpMethod.GET,
                endpoint,
                null,
                defaultHeaders,
                null
        );
    }

    public Response deleteUser(String userId) {
        String endpoint = Endpoints.USER_BY_ID.replace("{id}", userId);

        return apiClient.sendRequest(
                HttpMethod.DELETE,
                endpoint,
                null,
                defaultHeaders,
                null
        );
    }
}
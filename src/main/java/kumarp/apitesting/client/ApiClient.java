package kumarp.apitesting.client;

import java.util.Map;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import kumarp.apitesting.client.RequestBuilder;
import kumarp.apitesting.enums.HttpMethod;
import kumarp.apitesting.utils.LogContext;


public class ApiClient {

    public Response sendRequest(HttpMethod method,
                                String endpoint,
                                Object body,
                                Map<String, String> headers,
                                Map<String, Object> queryParams) {

        RequestSpecification request = RequestBuilder.getRequestSpec();

        if (headers != null) request.headers(headers);
        if (queryParams != null) request.queryParams(queryParams);
        if (body != null) request.body(body);

        // 🔹 Log Request
        LogContext.add(
                "Method: " + method +
                "\nEndpoint: " + endpoint +
                "\nHeaders: " + headers +
                "\nBody: " + body
        );

        Response response;

        switch (method) {
            case GET:
                response = request.when().get(endpoint);
                break;
            case POST:
                response = request.when().post(endpoint);
                break;
            case PUT:
                response = request.when().put(endpoint);
                break;
            case DELETE:
                response = request.when().delete(endpoint);
                break;
            default:
                throw new IllegalArgumentException("Invalid method");
        }

        // 🔹 Log Response
        LogContext.add(
                "Status: " + response.getStatusCode() +
                "\nBody: " + response.asPrettyString()
        );

        return response;
    }
}
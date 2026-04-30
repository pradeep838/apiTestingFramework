package kumarp.apitesting.services;





import java.util.HashMap;
import java.util.Map;

import kumarp.apitesting.client.ApiClient;
import kumarp.apitesting.config.ConfigManager;

public class BaseService {

    protected ApiClient apiClient;
    protected Map<String, String> defaultHeaders;

    public BaseService() {
        apiClient = new ApiClient();
        defaultHeaders = new HashMap<>();
        // common headers
        defaultHeaders.put("Content-Type", "application/json");

        // auth (from config)
        String token = ConfigManager.getInstance().get("x-api-key");
        defaultHeaders.put("x-api-key",token);
    }
}
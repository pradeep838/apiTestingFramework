package kumarp.apitesting.utils;

import io.qameta.allure.internal.shadowed.jackson.databind.ObjectMapper;

public class JsonUtility {
	
	public static String prettyJson(String json) {
	    try {
	        ObjectMapper mapper = new ObjectMapper();
	        Object obj = mapper.readValue(json, Object.class);
	    
	        return mapper.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
	    } catch (Exception e) {
	        return json; // fallback if not valid JSON
	    }
	}
}

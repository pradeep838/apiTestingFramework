package kumarp.apitesting.filters;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import kumarp.apitesting.utils.LogContext;
import static kumarp.apitesting.utils.JsonUtility.prettyJson;

public class LoggingFilter implements Filter {
    
	 
    @Override
    public Response filter(FilterableRequestSpecification requestSpec,
                           FilterableResponseSpecification responseSpec,
                           FilterContext ctx) {
//    	System.out.println("FILTER EXECUTED");
//    	LogContext.add("TEST LOG");
//    	System.out.println("LOGS IN LISTENER: " + LogContext.getLogs());
    	   // Request logging
//        LogContext.add("REQUEST:");
//        LogContext.add("URI: " + requestSpec.getURI());
//        LogContext.add("Method: " + requestSpec.getMethod());
//        LogContext.add("Headers: " + requestSpec.getHeaders());
//        LogContext.add("Body: " + requestSpec.getBody());
    	
    	LogContext.add("=========== REQUEST ===========");

    	LogContext.add("URL: " + requestSpec.getURI());
    	LogContext.add("METHOD: " + requestSpec.getMethod());

    	LogContext.add("\nHEADERS:\n" + requestSpec.getHeaders());

    	Object body = requestSpec.getBody();
    	LogContext.add("\nBODY:\n" + (body != null ? prettyJson(body.toString()) : "EMPTY"));

        Response response = ctx.next(requestSpec, responseSpec);

        // Response logging
//        LogContext.add("RESPONSE:");
//        LogContext.add("Status: " + response.getStatusCode());
//        LogContext.add("Body: " + response.getBody().asPrettyString());
        
        
        LogContext.add("\n=========== RESPONSE ===========");

        LogContext.add("STATUS: " + response.getStatusCode());

        LogContext.add("\nBODY:\n" + prettyJson(response.getBody().asString()));

        return response;
    }
}

package kumarp.apitesting.utils;

public class ExtentLogger {

    private static ThreadLocal<StringBuilder> logs = ThreadLocal.withInitial(StringBuilder::new);

    public static void add(String message) {
        logs.get().append(message).append("\n\n");
    }

    public static String getLogs() {
        return logs.get().toString();
    }

    public static void clear() {
        logs.remove();
    }

	public static void logRequest(String string) {
		// TODO Auto-generated method stub
		
	}
    
//    private static ExtentTest getTest() {
//        return ExtentTestListener.getTest();
//    }
//
//    public static void logRequest(String request) {
//        getTest().info("REQUEST:\n" + request);
//    }
//
//    public static void logResponse(String response) {
//        getTest().info("RESPONSE:\n" + response);
//    }
}
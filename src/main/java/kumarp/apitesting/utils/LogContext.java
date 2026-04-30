package kumarp.apitesting.utils;

public class LogContext {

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
}





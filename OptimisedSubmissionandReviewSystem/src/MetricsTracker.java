public class MetricsTracker {
    private static int methodCalls = 0;

    public static void reset() {
        methodCalls = 0;
    }

    public static void count() {
        methodCalls++;
    }

    public static int getMethodCalls() {
        return methodCalls;
    }
}
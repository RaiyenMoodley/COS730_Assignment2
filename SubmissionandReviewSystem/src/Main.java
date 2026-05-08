public class Main {
    public static void main(String[] args) {
        int endRun = 6;
        for (int run = 1; run < endRun; run++) {
            System.out.println("Run: " + run);
            long startTime = System.nanoTime();
            Researcher researcher = new Researcher();
            UI ui = new UI();

            Submission submission = new Submission("S001", "AI Research Paper", true);

            researcher.submitResearchOutput(ui, submission);
            long endTime = System.nanoTime();
            double timeMS = (endTime - startTime) / 1_000_000.0;
            System.out.println("Baseline Time: " + timeMS + "ms");
            System.out.println("Method Calls: " + MetricsTracker.getMethodCalls());
            MetricsTracker.reset();
        }
    }
}
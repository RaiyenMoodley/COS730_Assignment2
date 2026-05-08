public class Main {
    public static void main(String[] args) {
        int endRun = 6;
        for (int run = 1; run < endRun; run++) {
            System.out.println("Run: " + run);
            long startTime = System.nanoTime();
            Validator validator = new Validator();
            Database repository = new Database();
            ReviewerManager reviewerService = new ReviewerManager();
            EvaluationManager evaluationManager = new EvaluationManager();
            DecisionPolicy decisionPolicy = new DecisionPolicy();
            NotificationService notificationService = new NotificationService();

            SubmissionController controller = new SubmissionController(
                    validator,
                    repository,
                    reviewerService,
                    evaluationManager,
                    decisionPolicy,
                    notificationService
            );

            UI ui = new UI(controller);
            Researcher researcher = new Researcher("R001", "Raiyen");

            Submission submission = new Submission("S001", "AI Research Paper", true);

            researcher.submitResearchOutput(ui, submission);
            long endTime = System.nanoTime();
            double timeMS = (endTime - startTime) / 1_000_000.0;
            System.out.println("Optimised Time: " + timeMS + "ms");
            System.out.println("Method call: " + MetricsTracker.getMethodCalls());
            MetricsTracker.reset();
        }
    }
}
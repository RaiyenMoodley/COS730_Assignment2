public class UI {
    private SubmissionController controller = new SubmissionController();

    public void submitResearchOutput(Submission submission) {
        MetricsTracker.count();
        System.out.println("UI -> SubmissionController: submit()");
        controller.submit(submission);
    }

    public void sendNotification(String message) {
        MetricsTracker.count();
        System.out.println("UI -> Researcher: " + message);
    }
}
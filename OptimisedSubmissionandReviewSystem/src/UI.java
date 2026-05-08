public class UI {
    private SubmissionController controller;

    public UI(SubmissionController controller) {
        this.controller = controller;
    }

    public void submitResearchOutput(Researcher researcher, Submission submission) {
        MetricsTracker.count();
        System.out.println("UI -> SubmissionController: submit()");
        controller.submit(researcher, submission);
    }
}
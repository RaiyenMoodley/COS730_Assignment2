public class Researcher {
    public void submitResearchOutput(UI ui, Submission submission) {
        MetricsTracker.count();
        System.out.println("Researcher -> UI: submitResearchOutput()");
        ui.submitResearchOutput(submission);
    }
}
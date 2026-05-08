public class Researcher {
    private String id;
    private String name;

    public Researcher(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void submitResearchOutput(UI ui, Submission submission) {
        System.out.println("Researcher -> UI: submitResearchOutput()");
        ui.submitResearchOutput(this, submission);
    }

    public String getName() {
        return name;
    }
}
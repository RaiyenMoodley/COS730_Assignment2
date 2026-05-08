public class Database {
    public void save(Submission submission) {
        MetricsTracker.count();
        System.out.println("SubmissionRepository: saved submission " + submission.getId());
    }
}
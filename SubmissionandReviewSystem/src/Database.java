public class Database {
    public void storeSubmission(Submission submission) {
        MetricsTracker.count();
        System.out.println("Database: storing submission " + submission.getId());
    }
}
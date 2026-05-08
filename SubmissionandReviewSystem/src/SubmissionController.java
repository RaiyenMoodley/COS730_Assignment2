import java.util.List;

public class SubmissionController {
    private Validator validator = new Validator();
    private Database database = new Database();
    private ReviewerManager reviewerManager = new ReviewerManager();
    private EvaluationManager evaluationManager = new EvaluationManager();
    private NotificationService notificationService = new NotificationService();

    public void submit(Submission submission) {
        MetricsTracker.count();
        System.out.println("SubmissionController -> Validator: validateFormat()");
        boolean isValid = validator.validateFormat(submission);

        if (!isValid) {
            System.out.println("Validator -> SubmissionController: return error");
            return;
        }

        System.out.println("SubmissionController -> Database: storeSubmission()");
        database.storeSubmission(submission);

        System.out.println("Database -> SubmissionController: confirmation");

        System.out.println("SubmissionController -> ReviewerManager: getAvailableReviewers()");
        List<Reviewer> reviewerList = reviewerManager.getAvailableReviewers();

        System.out.println("SubmissionController -> ReviewerManager: assignReviewers()");
        List<Reviewer> assignedReviewers = reviewerManager.assignReviewers(reviewerList);

        System.out.println("SubmissionController -> EvaluationManager: startEvaluation()");
        evaluationManager.startEvaluation(submission, assignedReviewers);

        String result = evaluationManager.applyRules();

        if (result.equals("ACCEPTED")) {
            notificationService.notifyAcceptance();
        } else if (result.equals("REJECTED")) {
            notificationService.notifyRejection();
        } else {
            notificationService.notifyRevision();
        }
    }
}
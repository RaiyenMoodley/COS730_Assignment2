public class NotificationService {
    public void notify(Researcher researcher, Outcome outcome) {
        MetricsTracker.count();
        switch (outcome) {
            case INVALID_SUBMISSION:
                System.out.println("NotificationService -> Researcher: Submission rejected due to invalid format.");
                break;

            case REVIEW_ALLOCATION_FAILED:
                System.out.println("NotificationService -> Researcher: Submission pending because no reviewers are available.");
                break;

            case ACCEPTED:
                System.out.println("NotificationService -> Researcher: Submission accepted.");
                break;

            case REJECTED:
                System.out.println("NotificationService -> Researcher: Submission rejected due to low score.");
                break;

            case REVISION_REQUIRED:
                System.out.println("NotificationService -> Researcher: Revision required.");
                break;

            default:
                System.out.println("NotificationService -> Researcher: Unknown outcome.");
        }
    }
}
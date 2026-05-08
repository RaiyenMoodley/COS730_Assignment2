import java.util.ArrayList;
import java.util.List;

public class ReviewerManager {
    public ReviewerAssignmentResult assignReviewers(Submission submission) {
        MetricsTracker.count();
        List<Reviewer> reviewers = new ArrayList<>();

        reviewers.add(new Reviewer("REV001", 85));
        reviewers.add(new Reviewer("REV002", 78));
        reviewers.add(new Reviewer("REV003", 92));

        if (reviewers.isEmpty()) {
            System.out.println("ReviewerAssignmentService: no reviewers available");
            return new ReviewerAssignmentResult(false, reviewers);
        }

        System.out.println("ReviewerAssignmentService: reviewers assigned");
        return new ReviewerAssignmentResult(true, reviewers);
    }
}
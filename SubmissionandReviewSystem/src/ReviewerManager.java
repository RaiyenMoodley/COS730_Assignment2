import java.util.ArrayList;
import java.util.List;

public class ReviewerManager {
    public List<Reviewer> getAvailableReviewers() {
        MetricsTracker.count();
        System.out.println("ReviewerManager -> ReviewerManager: fetchReviewers()");
        List<Reviewer> reviewers = fetchReviewers();

        System.out.println("ReviewerManager -> ReviewerManager: checkWorkload()");
        checkWorkload(reviewers);

        return reviewers;
    }

    public List<Reviewer> fetchReviewers() {
        MetricsTracker.count();
        List<Reviewer> reviewers = new ArrayList<>();

        reviewers.add(new Reviewer("R1", 85));
        reviewers.add(new Reviewer("R2", 78));
        reviewers.add(new Reviewer("R3", 92));

        System.out.println("ReviewerManager: reviewerList returned");
        return reviewers;
    }

    public void checkWorkload(List<Reviewer> reviewers) {
        MetricsTracker.count();
        System.out.println("ReviewerManager: checking reviewer workload");
    }

    public List<Reviewer> assignReviewers(List<Reviewer> reviewers) {
        MetricsTracker.count();
        List<Reviewer> assigned = new ArrayList<>();

        System.out.println("ReviewerManager -> Reviewer: assignReview()");
        for (Reviewer reviewer : reviewers) {
            reviewer.assignReview();
            assigned.add(reviewer);
        }

        return assigned;
    }
}
import java.util.List;

public class ReviewerAssignmentResult {
    private boolean reviewersAvailable;
    private List<Reviewer> assignedReviewers;

    public ReviewerAssignmentResult(boolean reviewersAvailable, List<Reviewer> assignedReviewers) {
        this.reviewersAvailable = reviewersAvailable;
        this.assignedReviewers = assignedReviewers;
    }

    public boolean hasReviewers() {
        return reviewersAvailable && assignedReviewers != null && !assignedReviewers.isEmpty();
    }

    public List<Reviewer> getAssignedReviewers() {
        return assignedReviewers;
    }
}
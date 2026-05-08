public class Reviewer {
    private String reviewerId;
    private int score;

    public Reviewer(String reviewerId, int score) {
        this.reviewerId = reviewerId;
        this.score = score;
    }

    public void assignReview() {
        MetricsTracker.count();
        System.out.println("Reviewer " + reviewerId + ": review assigned");
    }

    public int submitScore() {
        MetricsTracker.count();
        System.out.println("Reviewer " + reviewerId + " -> EvaluationManager: submitScore()");
        return score;
    }
}
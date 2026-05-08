public class Reviewer {
    private String reviewerId;
    private int score;

    public Reviewer(String reviewerId, int score) {
        this.reviewerId = reviewerId;
        this.score = score;
    }

    public int submitScore() {
        return score;
    }

    public String getReviewerId() {
        return reviewerId;
    }
}
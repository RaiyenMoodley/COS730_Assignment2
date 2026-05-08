import java.util.List;

public class EvaluationManager {
    public EvaluationSummary evaluate(Submission submission, ReviewerAssignmentResult assignmentResult) {
        MetricsTracker.count();
        List<Reviewer> reviewers = assignmentResult.getAssignedReviewers();

        int total = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (Reviewer reviewer : reviewers) {
            int score = reviewer.submitScore();

            total += score;

            if (score < min) {
                min = score;
            }

            if (score > max) {
                max = score;
            }
        }

        double average = (double) total / reviewers.size();
        boolean consensusReached = (max - min) <= 20;

        System.out.println("EvaluationManager: average score = " + average);
        System.out.println("EvaluationManager: consensus reached = " + consensusReached);

        return new EvaluationSummary(average, consensusReached);
    }
}
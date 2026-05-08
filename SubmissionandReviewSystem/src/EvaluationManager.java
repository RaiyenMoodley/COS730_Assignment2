import java.util.ArrayList;
import java.util.List;

public class EvaluationManager {
    private List<Integer> scores = new ArrayList<>();
    private double average;
    private boolean consensus;

    public void startEvaluation(Submission submission, List<Reviewer> reviewers) {
        MetricsTracker.count();
        System.out.println("EvaluationManager: starting evaluation for " + submission.getTitle());

        for (Reviewer reviewer : reviewers) {
            System.out.println("EvaluationManager -> Reviewer: submitScore()");
            int score = reviewer.submitScore();
            submitScore(score);
        }

        System.out.println("EvaluationManager -> EvaluationManager: calculateAverage()");
        calculateAverage();

        System.out.println("EvaluationManager -> EvaluationManager: checkConsensus()");
        checkConsensus();
    }

    public void submitScore(int score) {
        MetricsTracker.count();
        scores.add(score);
        System.out.println("EvaluationManager: score received = " + score);
    }

    public void calculateAverage() {
        MetricsTracker.count();
        int total = 0;

        for (int score : scores) {
            total += score;
        }

        average = (double) total / scores.size();
        System.out.println("EvaluationManager: average score = " + average);
    }

    public void checkConsensus() {
        MetricsTracker.count();
        int min = scores.get(0);
        int max = scores.get(0);

        for (int score : scores) {
            if (score < min) {
                min = score;
            }

            if (score > max) {
                max = score;
            }
        }

        consensus = (max - min) <= 20;
        System.out.println("EvaluationManager: consensus = " + consensus);
    }

    public String applyRules() {
        MetricsTracker.count();
        System.out.println("EvaluationManager -> EvaluationManager: applyRules()");

        if (average >= 75 && consensus) {
            return "ACCEPTED";
        } else if (average < 50) {
            return "REJECTED";
        } else {
            return "REVISION";
        }
    }
}
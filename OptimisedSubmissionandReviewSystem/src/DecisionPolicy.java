public class DecisionPolicy {
    public Outcome decide(ValidationResult validationResult, ReviewerAssignmentResult assignmentResult, EvaluationSummary evaluationSummary) {
        MetricsTracker.count();
        if (validationResult == null || !validationResult.isValid()) {
            return Outcome.INVALID_SUBMISSION;
        }

        if (assignmentResult == null || !assignmentResult.hasReviewers()) {
            return Outcome.REVIEW_ALLOCATION_FAILED;
        }

        double averageScore = evaluationSummary.getAverageScore();
        boolean consensusReached = evaluationSummary.isConsensusReached();

        if (averageScore >= 75 && consensusReached) {
            return Outcome.ACCEPTED;
        }

        if (averageScore < 50) {
            return Outcome.REJECTED;
        }

        return Outcome.REVISION_REQUIRED;
    }
}
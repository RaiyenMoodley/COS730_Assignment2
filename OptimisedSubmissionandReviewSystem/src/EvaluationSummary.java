public class EvaluationSummary {
    private double averageScore;
    private boolean consensusReached;

    public EvaluationSummary(double averageScore, boolean consensusReached) {
        this.averageScore = averageScore;
        this.consensusReached = consensusReached;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public boolean isConsensusReached() {
        return consensusReached;
    }
}
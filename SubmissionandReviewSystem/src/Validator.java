public class Validator {
    public boolean validateFormat(Submission submission) {
        MetricsTracker.count();
        System.out.println("Validator: checking submission format");

        if (submission.isValidFormat()) {
            System.out.println("Validator -> SubmissionController: valid");
            return true;
        } else {
            System.out.println("Validator -> SubmissionController: invalid");
            return false;
        }
    }
}
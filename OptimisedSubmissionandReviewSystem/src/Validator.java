public class Validator {
    public ValidationResult validate(Submission submission) {
        MetricsTracker.count();
        if (submission.isValidFormat()) {
            System.out.println("SubmissionValidator: submission format valid");
            return new ValidationResult(true, "Submission format is valid.");
        }

        System.out.println("SubmissionValidator: submission format invalid");
        return new ValidationResult(false, "Submission format is invalid.");
    }
}
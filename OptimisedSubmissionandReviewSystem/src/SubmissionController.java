public class SubmissionController {
    private Validator validator;
    private Database repository;
    private ReviewerManager reviewerManager;
    private EvaluationManager evaluationManager;
    private DecisionPolicy decisionPolicy;
    private NotificationService notificationService;

    public SubmissionController(
            Validator validator,
            Database repository,
            ReviewerManager reviewerManager,
            EvaluationManager evaluationManager,
            DecisionPolicy decisionPolicy,
            NotificationService notificationService
    ) {
        this.validator = validator;
        this.repository = repository;
        this.reviewerManager = reviewerManager;
        this.evaluationManager = evaluationManager;
        this.decisionPolicy = decisionPolicy;
        this.notificationService = notificationService;
    }

    public void submit(Researcher researcher, Submission submission) {
        MetricsTracker.count();
        System.out.println("SubmissionController -> SubmissionValidator: validate()");

        ValidationResult validationResult = validator.validate(submission);

        if (!validationResult.isValid()) {
            Outcome outcome = decisionPolicy.decide(validationResult, null, null);
            notificationService.notify(researcher, outcome);
            return;
        }

        System.out.println("SubmissionController -> SubmissionRepository: save()");
        repository.save(submission);

        System.out.println("SubmissionController -> ReviewerAssignmentService: assignReviewers()");
        ReviewerAssignmentResult assignmentResult = reviewerManager.assignReviewers(submission);

        if (!assignmentResult.hasReviewers()) {
            Outcome outcome = decisionPolicy.decide(validationResult, assignmentResult, null);
            notificationService.notify(researcher, outcome);
            return;
        }

        System.out.println("SubmissionController -> EvaluationManager: evaluate()");
        EvaluationSummary evaluationSummary = evaluationManager.evaluate(
                submission,
                assignmentResult
        );

        System.out.println("SubmissionController -> DecisionPolicy: decide()");
        Outcome outcome = decisionPolicy.decide(
                validationResult,
                assignmentResult,
                evaluationSummary
        );

        System.out.println("SubmissionController -> NotificationService: notify()");
        notificationService.notify(researcher, outcome);
    }
}
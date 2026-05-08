# COS730 Assignment 2: Submission and Review System

This repository contains two Java implementations of a research submission and review workflow:

- `SubmissionandReviewSystem` (baseline/original design)
- `OptimisedSubmissionandReviewSystem` (refactored and optimized design)

Both versions simulate the same high-level process:

1. A researcher submits a paper
2. The submission is validated
3. Reviewers are assigned
4. Scores are evaluated
5. A final outcome is sent as a notification

## Project Structure

```text
COS730_Assignment2/
├── SubmissionandReviewSystem/
│   └── src/
│       ├── Main.java
│       ├── UI.java
│       ├── SubmissionController.java
│       ├── Validator.java
│       ├── Database.java
│       ├── ReviewerManager.java
│       ├── Reviewer.java
│       ├── EvaluationManager.java
│       ├── NotificationService.java
│       ├── Researcher.java
│       ├── Submission.java
│       └── MetricsTracker.java
└── OptimisedSubmissionandReviewSystem/
    └── src/
        ├── Main.java
        ├── UI.java
        ├── SubmissionController.java
        ├── Validator.java
        ├── ValidationResult.java
        ├── Database.java
        ├── ReviewerManager.java
        ├── ReviewerAssignmentResult.java
        ├── Reviewer.java
        ├── EvaluationManager.java
        ├── EvaluationSummary.java
        ├── DecisionPolicy.java
        ├── Outcome.java
        ├── NotificationService.java
        ├── Researcher.java
        ├── Submission.java
        └── MetricsTracker.java
```
## Build and Run

No external dependencies are required. Use the JDK (`javac` and `java`) from terminal.

### Run Baseline Version

```bash
cd SubmissionandReviewSystem/src
javac *.java
java Main
```

### Run Optimized Version

```bash
cd OptimisedSubmissionandReviewSystem/src
javac *.java
java Main
```

## Notes

- This codebase is educational and designed to illustrate architecture and optimization choices.
- Both versions currently use in-memory/mock behavior (for example fixed reviewer lists and scores).
- You can extend either version by adding:
  - dynamic reviewer allocation
  - persistence layer integration
  - richer validation and policy rules
  - automated tests and performance harnesses

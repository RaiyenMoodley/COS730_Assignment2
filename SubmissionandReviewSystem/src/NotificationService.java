public class NotificationService {
    public void notifyAcceptance() {
        MetricsTracker.count();
        System.out.println("NotificationService -> Researcher: notifyAcceptance()");
    }

    public void notifyRejection() {
        MetricsTracker.count();
        System.out.println("NotificationService -> Researcher: notifyRejection()");
    }

    public void notifyRevision() {
        MetricsTracker.count();
        System.out.println("NotificationService -> Researcher: notifyRevision()");
    }
}
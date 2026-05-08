public class Submission {
    private String id;
    private String title;
    private boolean validFormat;

    public Submission(String id, String title, boolean validFormat) {
        this.id = id;
        this.title = title;
        this.validFormat = validFormat;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isValidFormat() {
        return validFormat;
    }
}
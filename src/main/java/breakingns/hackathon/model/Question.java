package breakingns.hackathon.model;

public class Question {
    private final String text;
    private final String[] options;

    public Question(String text, String[] options) {
        this.text = text;
        this.options = options;
    }

    public String getText() { return text; }
    public String[] getOptions() { return options; }
}

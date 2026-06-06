package breakingns.hackathon;

public class hackathonQuestion {
    private final String text;
    private final String[] options;
    private final int[] scores; // pesos por área

    public hackathonQuestion(String text, String[] options, int[] scores) {
        this.text = text;
        this.options = options;
        this.scores = scores;
    }

    public String getText() {
        return text;
    }

    public String[] getOptions() {
        return options;
    }

    public int[] getScores() {
        return scores;
    }
}

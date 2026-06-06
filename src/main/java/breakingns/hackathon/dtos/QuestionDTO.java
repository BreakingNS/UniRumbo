package breakingns.hackathon.dtos;

public class QuestionDTO {
    private String text;
    private String[] options;

    public QuestionDTO() {}

    public QuestionDTO(String text, String[] options) {
        this.text = text;
        this.options = options;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String[] getOptions() { return options; }
    public void setOptions(String[] options) { this.options = options; }
}

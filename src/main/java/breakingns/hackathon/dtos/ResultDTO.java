package breakingns.hackathon.dtos;

public class ResultDTO {
    private String area;
    private int[] scores;

    public ResultDTO() {}

    public ResultDTO(String area, int[] scores) {
        this.area = area;
        this.scores = scores;
    }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public int[] getScores() { return scores; }
    public void setScores(int[] scores) { this.scores = scores; }
}

package breakingns.hackathon.service;

import breakingns.hackathon.hackathonQuestion;
import breakingns.hackathon.hackathonService;
import breakingns.hackathon.dtos.QuestionDTO;
import breakingns.hackathon.dtos.ResultDTO;

import java.util.ArrayList;
import java.util.List;

public class VocationalServiceImpl implements IVocationalService {
    private final hackathonService legacy;

    public VocationalServiceImpl() {
        this.legacy = new hackathonService();
    }

    @Override
    public List<QuestionDTO> getQuestions() {
        List<QuestionDTO> out = new ArrayList<>();
        for (hackathonQuestion q : legacy.getQuestions()) {
            out.add(new QuestionDTO(q.getText(), q.getOptions()));
        }
        return out;
    }

    @Override
    public ResultDTO evaluate(int[] answers) {
        String area = legacy.evaluate(answers);
        // En este ejemplo simple no retornamos scores detallados
        return new ResultDTO(area, new int[0]);
    }
}

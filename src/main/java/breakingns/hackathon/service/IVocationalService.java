package breakingns.hackathon.service;

import breakingns.hackathon.dtos.QuestionDTO;
import breakingns.hackathon.dtos.ResultDTO;

import java.util.List;

public interface IVocationalService {
    List<QuestionDTO> getQuestions();
    ResultDTO evaluate(int[] answers);
}

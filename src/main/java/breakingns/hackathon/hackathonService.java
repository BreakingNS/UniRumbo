package breakingns.hackathon;

import java.util.ArrayList;
import java.util.List;

public class hackathonService {
    private final List<hackathonQuestion> questions = new ArrayList<>();
    private final String[] areas = new String[]{"Técnica", "Creativa", "Social"};

    public hackathonService() {
        questions.add(new hackathonQuestion(
                "¿Te interesa resolver problemas prácticos o técnicos?",
                new String[]{"Mucho", "Algo", "Poco"},
                new int[]{2,0,0}
        ));

        questions.add(new hackathonQuestion(
                "¿Disfrutas actividades artísticas o de diseño?",
                new String[]{"Poco", "Mucho", "Algo"},
                new int[]{0,2,1}
        ));

        questions.add(new hackathonQuestion(
                "¿Te gusta trabajar en equipo y ayudar a otras personas?",
                new String[]{"Poco", "Algo", "Mucho"},
                new int[]{0,1,2}
        ));
    }

    public List<hackathonQuestion> getQuestions() {
        return questions;
    }

    public String evaluate(int[] answersIndices) {
        int[] totals = new int[areas.length];
        for (int i = 0; i < answersIndices.length && i < questions.size(); i++) {
            int idx = answersIndices[i];
            if (idx < 0 || idx >= areas.length) continue;
            totals[idx] += 1; // conteo simple por opción elegida
        }
        int best = 0;
        for (int i = 1; i < totals.length; i++) {
            if (totals[i] > totals[best]) best = i;
        }
        return areas[best];
    }
}

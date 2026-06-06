package breakingns.hackathon.controller;

import breakingns.hackathon.dtos.QuestionDTO;
import breakingns.hackathon.dtos.ResultDTO;
import breakingns.hackathon.service.IVocationalService;
import breakingns.hackathon.service.VocationalServiceImpl;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public class VocationalController {
    private final IVocationalService service;

    public VocationalController(IVocationalService service) { this.service = service; }

    public void runConsole() throws Exception {
        List<QuestionDTO> qs = service.getQuestions();
        int[] answers = new int[qs.size()];
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Iniciando test vocacional (demo console)");
        for (int i = 0; i < qs.size(); i++) {
            QuestionDTO q = qs.get(i);
            System.out.println();
            System.out.println((i+1)+". " + q.getText());
            String[] opts = q.getOptions();
            for (int j = 0; j < opts.length; j++) System.out.println("  " + j + ") " + opts[j]);
            System.out.print("Elección: ");
            String line = br.readLine();
            try { answers[i] = Integer.parseInt(line.trim()); } catch (Exception ex) { answers[i] = 0; }
        }

        ResultDTO res = service.evaluate(answers);
        System.out.println();
        System.out.println("Resultado orientativo: " + res.getArea());
    }

    public static void main(String[] args) throws Exception {
        VocationalController c = new VocationalController(new VocationalServiceImpl());
        c.runConsole();
    }
}

package breakingns.hackathon;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class hackathonRunner {
    public static void main(String[] args) throws Exception {
        hackathonService service = new hackathonService();
        int n = service.getQuestions().size();
        int[] answers = new int[n];
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Test vocacional (orientativo) - Responda con el número de la opción");

        for (int i = 0; i < n; i++) {
            hackathonQuestion q = service.getQuestions().get(i);
            System.out.println();
            System.out.println((i + 1) + ". " + q.getText());
            String[] opts = q.getOptions();
            for (int j = 0; j < opts.length; j++) {
                System.out.println("  " + j + ") " + opts[j]);
            }
            System.out.print("Elección: ");
            String line = br.readLine();
            try {
                int choice = Integer.parseInt(line.trim());
                if (choice < 0 || choice >= opts.length) choice = 0;
                answers[i] = choice;
            } catch (Exception ex) {
                answers[i] = 0;
            }
        }

        String area = service.evaluate(answers);
        System.out.println();
        System.out.println("Resultado orientativo: " + area);
    }
}

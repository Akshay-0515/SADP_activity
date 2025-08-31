package abstractfactory.evaluators;

public class JEEMcqEval implements McqEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per JEE Main MCQ question.");
    }
}
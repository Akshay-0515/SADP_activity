package abstractfactory.evaluators;

public class GATEMcqEval implements McqEvaluator {
    @Override
    public void evaluate(String response) {
        System.out.println("Evaluated " + response + " as per GATE Main MCQ question.");
    }
}